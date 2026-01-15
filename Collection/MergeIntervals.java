import java.util.*;

class MergeIntervals {
    public static void main(String[] args) {
        int[][] intervals = { {1, 3}, {2, 6}, {8, 10} };
        List<int[]> merged = mergeIntervals(intervals);

        // Print merged intervals
        for (int[] interval : merged) {
            System.out.println(Arrays.toString(interval));
        }
    }

    public static List<int[]> mergeIntervals(int[][] intervals) {
        List<int[]> result = new ArrayList<>();

        if (intervals.length == 0) return result;
  
        // Step 1: Sort intervals by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Step 2: Initialize the first interval
        int[] current = intervals[0];
		
        result.add(current);

        // Step 3: Iterate and merge
        for (int[] interval : intervals) {
			//System.out.println(current[1]);
            if (interval[0] <= current[1]) {
				System.out.println(interval[0]);
                // Overlapping → merge
                current[1] = Math.max(current[1], interval[1]);
            } else {
                // No overlap → add as new interval
                current = interval;
                result.add(current);
            }
        }

        return result;
    }
}
