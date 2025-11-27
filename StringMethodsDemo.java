public class StringMethodsDemo {
    public static void main(String[] args) {

        String str = "Java Programming";
        String str2 = "  Hello World  ";

        // 1️ length()
        System.out.println("Length: " + str.length());

        // 2️ charAt()
        System.out.println("Character at index 3: " + str.charAt(3));

        // 3️ concat()
        System.out.println("Concatenation: " + str.concat(" Language"));

        // 4️ equals() and equalsIgnoreCase()
        System.out.println("Equals: " + str.equals("Java Programming"));
        System.out.println("Equals Ignore Case: " + str.equalsIgnoreCase("java programming"));

        // 5️ toUpperCase() and toLowerCase()
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());

        // 6️ trim()
        System.out.println("Trimmed: '" + str2.trim() + "'");

        // 7️ substring()
        System.out.println("Substring from index 5: " + str.substring(5));
        System.out.println("Substring from 0 to 4: " + str.substring(0, 4));

        // 8️ contains()
        System.out.println("Contains 'Pro': " + str.contains("Pro"));

        // 9️ startsWith() and endsWith()
        System.out.println("Starts with 'Java': " + str.startsWith("Java"));
        System.out.println("Ends with 'ing': " + str.endsWith("ing"));

        // 10 indexOf() and lastIndexOf()
        System.out.println("Index of 'a': " + str.indexOf('a'));
        System.out.println("Last Index of 'a': " + str.lastIndexOf('a'));

        // 1️1️ replace()
        System.out.println("Replace 'a' with 'o': " + str.replace('a', 'o'));

        // 1️2️ split()
        String[] words = str.split(" ");
        System.out.println("Split words:");
        for (String word : words) {
            System.out.println(word);
        }

        // 1️3️ isEmpty()
        String empty = "";
        System.out.println("Is empty: " + empty.isEmpty());

        // 1️4️ join()
        String joined = String.join("-", "Java", "Python", "C++");
        System.out.println("Joined: " + joined);

        // 1️5️ compareTo()
        System.out.println("CompareTo: " + "Apple".compareTo("Banana")); // negative because A < B

        // 1️6️ valueOf()
        int num = 100;
        String strNum = String.valueOf(num);
        System.out.println("Value of num: " + strNum);
    }
}
