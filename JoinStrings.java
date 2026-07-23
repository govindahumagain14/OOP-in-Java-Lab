//Lab 2 - Q8) Java String Operations - Java Program To Join Two Java Strings.
public class JoinStrings {
    public static void main(String[] args) {
        // create first string
        String first = "Java ";
        // create second
        String second = "Programming";
        // join two strings using Concat()
        String joinedString = first.concat(second);
        System.out.println(joinedString);
        //String Concatenation
        System.out.println(first + "" + second);

    }
}
