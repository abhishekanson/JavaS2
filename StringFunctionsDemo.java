public class StringFunctionsDemo {

    public static void main(String[] args) {

        String s1 = "Hello";
        String s2 = new String("World");

        System.out.println("Original Strings:");
        System.out.println("s1 = " + s1);
        System.out.println("s2 = " + s2);
        System.out.println();

        System.out.println("Length of s1: " + s1.length());
        System.out.println();

        System.out.println("Uppercase: " + s1.toUpperCase());
        System.out.println("Lowercase: " + s1.toLowerCase());
        System.out.println();

        System.out.println("Character at index 1 in s1: " + s1.charAt(1));
        System.out.println();

        String a = "Java";
        String b = "java";

        System.out.println("Equals: " + a.equals(b));
        System.out.println("Equals Ignore Case: " + a.equalsIgnoreCase(b));
        System.out.println();

        String result = s1 + " " + s2;
        System.out.println("Concatenation: " + result);
        System.out.println();

        String text = "Java Programming";
        System.out.println("Contains 'Java'? " + text.contains("Java"));
        System.out.println();

        System.out.println("Substring(0,4): " + text.substring(0, 4));
        System.out.println("Substring(5): " + text.substring(5));
        System.out.println();

        System.out.println("Replace 'a' with 'o': " + a.replace("a", "o"));
        System.out.println();

        String fruits = "apple,banana,mango";
        String[] fruitArray = fruits.split(",");

        System.out.println("Split Example:");
        for (String fruit : fruitArray) {
            System.out.println(fruit);
        }
        System.out.println();

        String spaced = "   Hello Java   ";
        System.out.println("Before trim: '" + spaced + "'");
        System.out.println("After trim: '" + spaced.trim() + "'");
        System.out.println();

        String file = "image.png";
        System.out.println("Starts with 'image'? " + file.startsWith("image"));
        System.out.println("Ends with '.png'? " + file.endsWith(".png"));
        System.out.println();

        System.out.println("First index of 'a' in text: " + text.indexOf("a"));
        System.out.println("Last index of 'a' in text: " + text.lastIndexOf("a"));
        System.out.println();

        String emptyString = "";
        System.out.println("Is empty? " + emptyString.isEmpty());
        System.out.println();

        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        sb.insert(5, " Java");
        sb.delete(5, 10);

        System.out.println("StringBuilder Result: " + sb.toString());

    }
}
