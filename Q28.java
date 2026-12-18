public class Q28 {

    // Returns true only for the four valid direction characters.
    private static boolean isDirection(char ch) {
        return ch == 'N' || ch == 'S' || ch == 'E' || ch == 'W';
    }

    // Checks whether the valid direction characters form a palindrome.
    // Other characters are skipped without creating another string.
    public static boolean validDronePath(String log) {
        int left = 0;
        int right = log.length() - 1;

        while (left < right) {
            while (left < right && !isDirection(log.charAt(left))) {
                left++;
            }

            while (left < right && !isDirection(log.charAt(right))) {
                right--;
            }

            if (left < right) {
                if (log.charAt(left) != log.charAt(right)) {
                    return false;
                }

                left++;
                right--;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String log1 = "N- E.. . E, -N";
        String log2 = "S - W - N";
        String log3 = "W";
        String log4 = "--- . , ";
        String log5 = "N.S-E,S-N";

        System.out.println("Test Case 1: " + validDronePath(log1));
        System.out.println("Test Case 2: " + validDronePath(log2));
        System.out.println("Test Case 3: " + validDronePath(log3));
        System.out.println("Test Case 4: " + validDronePath(log4));
        System.out.println("Test Case 5: " + validDronePath(log5));
    }
}
