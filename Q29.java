public class Q29 {

    // Checks whether target is a subsequence of stream.
    public static boolean validateClickstream(String target, String stream) {
        int targetPointer = 0;
        int streamPointer = 0;

        while (targetPointer < target.length()
                && streamPointer < stream.length()) {

            if (target.charAt(targetPointer) == stream.charAt(streamPointer)) {
                targetPointer++;
            }

            // The stream pointer advances for every character.
            streamPointer++;
        }

        return targetPointer == target.length();
    }

    public static void main(String[] args) {
        System.out.println("Test Case 1: "
                + validateClickstream("abc", "ahbgdc"));
        System.out.println("Test Case 2: "
                + validateClickstream("axc", "ahbgdc"));
        System.out.println("Test Case 3: "
                + validateClickstream("acb", "ahbgdc"));
        System.out.println("Test Case 4: "
                + validateClickstream("", "ahbgdc"));
        System.out.println("Test Case 5: "
                + validateClickstream("abc", "ab"));
    }
}
