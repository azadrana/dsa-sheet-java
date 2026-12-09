package com.learning.jpa;

import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;

/** Small helper: counts the SQL statements Hibernate sends to the database. */
public final class SqlCounter {

    private final Statistics statistics;

    public SqlCounter(EntityManagerFactory emf) {
        this.statistics = emf.unwrap(SessionFactory.class).getStatistics();
    }

    public void reset() { statistics.clear(); }

    /** Every JDBC statement prepared (SELECT, INSERT, UPDATE, DELETE). */
    public long statements() { return statistics.getPrepareStatementCount(); }

    public long inserts() { return statistics.getEntityInsertCount(); }

    public long updates() { return statistics.getEntityUpdateCount(); }

    public long deletes() { return statistics.getEntityDeleteCount(); }
}
