public class Q25 {

    static int[] closestPair(int temps[], int target) {
        int left = 0;
        int right = temps.length - 1;

        int bestLeft = left;
        int bestRight = right;
        int minDiff = Integer.MAX_VALUE;

        while (left < right) {
            int sum = temps[left] + temps[right];
            int diff = Math.abs(sum - target);

            if (diff < minDiff) {
                minDiff = diff;
                bestLeft = left;
                bestRight = right;
            }

            if (sum == target) {
                break;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[] {temps[bestLeft], temps[bestRight]};
    }

    public static void main(String args[]) {
        int temps[] = {10, 22, 28, 29, 30, 40};
        int target = 54;

        int result[] = closestPair(temps, target);
        System.out.println("(" + result[0] + ", " + result[1] + ")");
    }
}
