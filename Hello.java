public class Hello {
    public static void main(String[] args) {
        // System.out.println("Hello, World!");

        // Integers --> byte, short, int, long
        byte b = 5;
        short s = 10;
        int i = 1000;
        long l = 12_34_56_78_9; 

        // Real numbers --> float, double
        float f = 10.54f; // single precision 
        double d = 12.23422; // double precision --> standard way

        // Characters --> char
        char c = 'a'; // 'a' --> integer --> binary --> store

        // Boolean --> true or false
        boolean bool = false;

        System.out.println(b + " , " + s + " , " + i + " , " + l); // 5 , 10 , 1000 , 123456789
        System.out.println(f + " , " + d); // 10.54 , 12.23422
        System.out.println(c); // a
        System.out.println(bool); // false


    }
}
