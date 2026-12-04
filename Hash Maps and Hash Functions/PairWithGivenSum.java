import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class PairWithGivenSum {
    // Returns the first pair of indices, or {-1, -1} if no pair exists.
    public static int[] findPair(int[] a, int target) {
        Map<Integer, Integer> index = new HashMap<>();

        for (int i = 0; i < a.length; i++) {
            int need = target - a[i];
            if (index.containsKey(need)) return new int[]{index.get(need), i};
            index.putIfAbsent(a[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] a = {8, 7, 2, 5, 3, 1};
        System.out.println(Arrays.toString(findPair(a, 10)));
    }
}
