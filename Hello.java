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

        // ---------------------------------------------------------------------------------------------------------------------------------------

        // Implicit conversion
        // (byte to int)
        byte b = 30;
        int i;
        i = b;
        System.out.println(i); // 30

        // character to int
        char c = 'a';
        int i;
        i = c;
        System.out.println(i); // 97

        // Explicit consversion
        int i = 300;
        byte b;
        b = (byte) i;
        System.out.println(b); // 300 % 256 = 44

        // Truncating conversion
        float f = 15.654f;
        int i;
        i = (int) f;
        System.out.println(i); // 15


        // Boolean to any data type 
        // These conversions are not possible
        // boolean bool = false;
        // int i;
        // i = bool;

        byte b = 100;
        b = (byte) (b*2);
        System.out.println(b); // -56
        // For 50 --> 50 * 2 = 100 --> 100 % 256 = 100
        // For 100 --> 100 * 2 = 200 --> 200 % 256 = 200

        byte b = 127;
        b = (byte) (b+1);
        System.out.println(b); // -128

    }
}
