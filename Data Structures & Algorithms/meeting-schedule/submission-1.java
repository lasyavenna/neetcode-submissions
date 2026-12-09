/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

// are the start times ordered? 
class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        intervals.sort(Comparator.comparingInt(i -> i.start));
        int endPrev = 0;
        for (Interval interval : intervals) {
            if (interval.start < endPrev) {
                return false;
            }
            endPrev = interval.end;
        }

        return true;
    }
}
