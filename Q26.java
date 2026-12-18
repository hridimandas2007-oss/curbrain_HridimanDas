import java.util.Arrays;

public class Q26 {

    // Moves all even numbers to the front using Lomuto's
    // same-direction slow/fast pointer technique.
    public static void segregateEvens(int arr[]) {
        int slow = 0;

        for (int fast = 0; fast < arr.length; fast++) {
            if (arr[fast] % 2 == 0) {
                int temp = arr[slow];
                arr[slow] = arr[fast];
                arr[fast] = temp;
                slow++;
            }
        }
    }

    public static void main(String[] args) {
        int arr1[] = {3, 1, 2, 4, 7, 6};
        int arr2[] = {2, 4, 6};
        int arr3[] = {1, 3, 5, 7};
        int arr4[] = {1, 0, -3, -2};
        int arr5[] = {};

        int testCases[][] = {arr1, arr2, arr3, arr4, arr5};

        for (int i = 0; i < testCases.length; i++) {
            segregateEvens(testCases[i]);
            System.out.println("Test Case " + (i + 1) + ": "
                    + Arrays.toString(testCases[i]));
        }
    }
}
