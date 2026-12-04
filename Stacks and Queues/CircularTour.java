public class CircularTour {
    // Each row contains {petrol, distance to next pump}.
    public static int startingPoint(int[][] pumps) {
        int total = 0, balance = 0, start = 0;

        for (int i = 0; i < pumps.length; i++) {
            int diff = pumps[i][0] - pumps[i][1];
            total += diff;
            balance += diff;

            if (balance < 0) {
                start = i + 1;
                balance = 0;
            }
        }
        return total >= 0 && start < pumps.length ? start : -1;
    }

    public static void main(String[] args) {
        int[][] pumps = {{4, 6}, {6, 5}, {7, 3}, {4, 5}};
        System.out.println(startingPoint(pumps));
    }
}
