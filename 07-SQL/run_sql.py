"""
Runs every lesson's queries.sql against a fresh copy of the sample database (SQLite, in memory)
and shows the result of each query in an  /* Output: ... */  block right under it.

    python run_sql.py            # check: fail if any stored output is out of date (used by CI)
    python run_sql.py --write    # regenerate all output blocks
    python run_sql.py FILE.sql   # just print the results of one file

Only the Python standard library is needed.
"""
import pathlib
import sqlite3
import sys

ROOT = pathlib.Path(__file__).resolve().parent
SETUP = [ROOT / "00-Sample-Database" / "schema.sql", ROOT / "00-Sample-Database" / "data.sql"]
OUTPUT_START = "/* Output:"
OUTPUT_END = "*/"


def fresh_db():
    db = sqlite3.connect(":memory:", isolation_level=None)   # autocommit; files control BEGIN/COMMIT
    db.execute("PRAGMA foreign_keys = ON")
    for path in SETUP:
        db.executescript(path.read_text(encoding="utf-8"))
    return db


def fmt(value):
    if value is None:
        return "NULL"
    if isinstance(value, float):
        return f"{value:.2f}".rstrip("0").rstrip(".") if value != int(value) else f"{value:.1f}"
    return str(value)


def render(cursor, db):
    """Turn a cursor result into a small text table."""
    if cursor.description is None:                       # INSERT/UPDATE/DELETE/DDL
        changed = db.total_changes - render.last_changes
        return ["OK"] if changed == 0 else [f"({changed} row{'s' if changed != 1 else ''} affected)"]
    headers = [d[0] for d in cursor.description]
    rows = [[fmt(v) for v in row] for row in cursor.fetchall()]
    if headers == ["id", "parent", "notused", "detail"]:   # EXPLAIN QUERY PLAN: keep only the readable part
        return ["QUERY PLAN"] + ["  " + r[3] for r in rows]
    widths = [max(len(h), *(len(r[i]) for r in rows)) if rows else len(h) for i, h in enumerate(headers)]
    line = lambda cells: " | ".join(c.ljust(w) for c, w in zip(cells, widths)).rstrip()
    out = [line(headers), "-+-".join("-" * w for w in widths)]
    out += [line(r) for r in rows]
    out.append(f"({len(rows)} row{'s' if len(rows) != 1 else ''})")
    return out


render.last_changes = 0


def process(path):
    """Return the file text with fresh output blocks."""
    db = fresh_db()
    result, statement, skipping = [], [], False
    process.unexpected = []
    for raw in path.read_text(encoding="utf-8").splitlines():
        if skipping:                                     # drop the old output block
            skipping = raw.strip() != OUTPUT_END
            continue
        if raw.strip() == OUTPUT_START:
            skipping = True
            continue
        result.append(raw)
        code = raw.split("--", 1)[0].strip()             # ignore comment lines/trailing comments
        if not code and not statement:
            continue
        statement.append(raw)
        sql = "\n".join(statement)
        if not sqlite3.complete_statement(sql):
            continue
        statement = []
        render.last_changes = db.total_changes
        try:
            cursor = db.execute(sql)
            lines = render(cursor, db)
        except sqlite3.Error as error:                   # some lessons show errors on purpose
            lines = [f"ERROR: {error}"]
            if "expect error" not in sql:                # mark intentional errors with "-- expect error"
                process.unexpected.append(f"{path.name}: {error}")
        if sql.lstrip().upper().startswith(("BEGIN", "COMMIT", "ROLLBACK", "SAVEPOINT", "RELEASE")):
            continue                                     # no output block for transaction control
        result.append(OUTPUT_START)
        result += lines
        result.append(OUTPUT_END)
    if statement:
        raise SystemExit(f"{path}: unfinished statement (missing ';'): {' '.join(statement)[:80]}")
    return "\n".join(result) + "\n"


def main(args):
    if args and args[0].endswith(".sql"):
        print(process(pathlib.Path(args[0])))
        return 0
    write = "--write" in args
    files = sorted(ROOT.glob("[0-9][0-9]-*/queries.sql"))
    stale, errors = [], []
    for path in files:
        new = process(path)
        errors += process.unexpected
        if new != path.read_text(encoding="utf-8"):
            if write:
                path.write_text(new, encoding="utf-8", newline="\n")
            stale.append(path.relative_to(ROOT))
    print(f"{len(files)} query files, {'updated' if write else 'out of date'}: {[str(s) for s in stale] or 'none'}")
    if errors:
        for error in errors:
            print("Unexpected SQL error:", error)
        return 1
    return 0 if (write or not stale) else 1


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))
