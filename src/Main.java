import java.util.function.Consumer;


public class Main {
    public static void main(String[] args) {

     //   Create a lambda expression that takes a single string parameter and prints it in uppercase.
    Consumer<String> printUpper= s-> System.out.println(s.toUpperCase());
    printUpper.accept("Hello world");
    }
}