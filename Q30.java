import java.util.Arrays;

public class Q30 {

    // Returns the squares in sorted order using two pointers.
    // long[] prevents overflow when squaring any int value.
    public static long[] sortedSquares(int nums[]) {
        int n = nums.length;
        long result[] = new long[n];

        int left = 0;
        int right = n - 1;

        for (int index = n - 1; index >= 0; index--) {
            long leftSquare = (long) nums[left] * nums[left];
            long rightSquare = (long) nums[right] * nums[right];

            if (leftSquare > rightSquare) {
                result[index] = leftSquare;
                left++;
            } else {
                result[index] = rightSquare;
                right--;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int nums1[] = {-4, -1, 0, 3, 10};
        int nums2[] = {-7, -3, 2, 3, 11};
        int nums3[] = {-5, -3, -1};
        int nums4[] = {0, 2, 4};
        int nums5[] = {-5};

        System.out.println("Test Case 1: " + Arrays.toString(sortedSquares(nums1)));
        System.out.println("Test Case 2: " + Arrays.toString(sortedSquares(nums2)));
        System.out.println("Test Case 3: " + Arrays.toString(sortedSquares(nums3)));
        System.out.println("Test Case 4: " + Arrays.toString(sortedSquares(nums4)));
        System.out.println("Test Case 5: " + Arrays.toString(sortedSquares(nums5)));
    }
}
