public class SortString {
    public static void main(String[] args) {
        String input = "programming";

        // Convert string to char array
        char[] chars = input.toCharArray();

        // Manual sorting using Bubble Sort
        for (int i = 0; i < chars.length - 1; i++) {
            for (int j = 0; j < chars.length - i - 1; j++) {
                if (chars[j] > chars[j + 1]) {
                    // Swap characters
                    char temp = chars[j];
                    chars[j] = chars[j + 1];
                    chars[j + 1] = temp;
                }
            }
        }

        // Convert sorted char array back to string
        String sortedString = new String(chars);

        System.out.println("Original String: " + input);
        System.out.println("Sorted String: " + sortedString);
    }
}