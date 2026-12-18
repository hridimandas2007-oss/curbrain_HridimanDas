public class Q27 {

    // Checks whether two distinct books add up to the budget.
    // The prices array must already be sorted.
    public static boolean bookBudget(int prices[], int budget) {
        int left = 0;
        int right = prices.length - 1;

        while (left < right) {
            long sum = (long) prices[left] + prices[right];

            if (sum == budget) {
                return true;
            } else if (sum < budget) {
                left++;
            } else {
                right--;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int prices1[] = {5, 10, 15, 20, 25};
        int prices2[] = {5, 10, 15};
        int prices3[] = {10, 15, 15, 20};
        int prices4[] = {5, 10, 20};
        int prices5[] = {20};

        System.out.println("Test Case 1: " + bookBudget(prices1, 35));
        System.out.println("Test Case 2: " + bookBudget(prices2, 30));
        System.out.println("Test Case 3: " + bookBudget(prices3, 30));
        System.out.println("Test Case 4: " + bookBudget(prices4, 10));
        System.out.println("Test Case 5: " + bookBudget(prices5, 20));
    }
}
