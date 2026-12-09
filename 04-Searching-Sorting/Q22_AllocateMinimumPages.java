/*
 * Q22. Allocate Minimum Number of Pages
 * Companies: Google, Infosys, Codenation, Amazon, Microsoft
 *
 * Problem : Books (in order) have pages[i]. Give contiguous books to m students so that
 *           the MAXIMUM pages given to any student is MINIMUM.
 * Example : pages = [12, 34, 67, 90], m = 2  ->  113   ([12,34,67] and [90])
 *
 * Approach: Binary Search on the answer (max pages per student).
 *   low = largest single book, high = sum of all pages.
 *   For a limit 'mid', greedily count students needed. If <= m, mid works -> go lower.
 * Time: O(n log(sum))   Space: O(1)
 */
public class Q22_AllocateMinimumPages {

    static int findPages(int[] pages, int students) {
        if (students > pages.length) return -1;      // each student needs at least one book
        int low = 0, high = 0;
        for (int p : pages) {
            low = Math.max(low, p);                  // someone must read the biggest book
            high += p;                               // one student reads everything
        }

        int answer = high;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (studentsNeeded(pages, mid) <= students) {
                answer = mid;                        // possible, try smaller limit
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }

    // how many students are needed if nobody can read more than 'limit' pages
    static int studentsNeeded(int[] pages, int limit) {
        int count = 1, current = 0;
        for (int p : pages) {
            if (current + p > limit) {   // give remaining books to a new student
                count++;
                current = p;
            } else {
                current += p;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(findPages(new int[]{12, 34, 67, 90}, 2)); // 113
    }
}
