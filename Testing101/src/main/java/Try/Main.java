package Try;

import java.util.ArrayList;
import java.util.List;

//You have an OuterClass with a private variable message = "Hello".
// Create a regular inner class that prints it, a static nested class that has its own message,
// and an anonymous inner class implementing a Greeting interface with a greet() method.
// Show all three in main()
interface Greet{
    void greet();
}
class Outer {
    private final String vari = "Hello";
    class Inner{
        void print(){
            System.out.println(vari);
        }
    }
    static class Inner2{
        void print(){
            System.out.println("static");
        }
    }
}

class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Hello");
        list.add(123); // compile error — caught early
    }
}
