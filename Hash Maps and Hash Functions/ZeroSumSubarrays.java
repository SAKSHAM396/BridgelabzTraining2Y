import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ZeroSumSubarrays {
    // Returns each zero-sum subarray as {startIndex, endIndex}.
    public static List<int[]> findAll(int[] a) {
        List<int[]> result = new ArrayList<>();
        Map<Long, List<Integer>> seen = new HashMap<>();
        seen.computeIfAbsent(0L, x -> new ArrayList<>()).add(-1);

        long sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
            List<Integer> starts = seen.get(sum);
            if (starts != null) {
                for (int start : starts) result.add(new int[]{start + 1, i});
            }
            seen.computeIfAbsent(sum, x -> new ArrayList<>()).add(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, -3, 3, -1, -2};
        for (int[] range : findAll(a))
            System.out.println(range[0] + " to " + range[1]);
    }
}
