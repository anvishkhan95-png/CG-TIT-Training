public class BestProfitStreak {
    public static int findMaxProfit(int[] profit) {
        int currentSum = profit[0];
        int maxSum = profit[0];
        for (int i = 0; i < profit.length; i++) {
            currentSum = Math.max(profit[i], currentSum + profit[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int[] profit = { -2, 1, -3, 4, -1, 2, 1, -5 };
        int result = findMaxProfit(profit);
        System.out.println("Best Unbroken Streak Total: " + result);
    }
}
