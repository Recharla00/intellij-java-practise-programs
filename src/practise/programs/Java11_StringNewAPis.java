package practise.programs;

public class Java11_StringNewAPis {
    static void main(String[] args) {

        //Run programs without compiling separately
        // java Hello.java ✅✅✅


        // ✔ Example (Java 11): var keyword for local variable type inference
        var name = "Prasad" + 10+ 10.0; // No need to write String
        System.out.println(name);

        //✅ 1. .isBlank() - Checks if the string is empty or only spaces.
        System.out.println("   ".isBlank());   // true
        System.out.println("Hi".isBlank());    // false
        System.out.println("".isBlank());      // true

        //✅ 2. .lines() - Splits a string into multiple lines and returns a Stream.
        String text = "Hello World\nJava";
        text.lines().forEach(System.out::println);

        //✅ 3. .repeat(int n) - Repeats the string n times.
        System.out.println("Hi Prasad ".repeat(3));

        //✅ 4. .strip() - Removes spaces from the start and end (Unicode-friendly, better than trim).
        System.out.println("  Java  ".strip());  // "Java"
        System.out.println("\n Hello \t".strip()); // "Hello"
    }

}
