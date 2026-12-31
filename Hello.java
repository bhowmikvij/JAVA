public class Hello {
    public static void main(String[] args) {
        // // System.out.println("Hello, World!");

        // // Integers --> byte, short, int, long
        // byte b = 5;
        // short s = 10;
        // int i = 1000;
        // long l = 12_34_56_78_9; 

        // // Real numbers --> float, double
        // float f = 10.54f; // single precision 
        // double d = 12.23422; // double precision --> standard way

        // // Characters --> char
        // char c = 'a'; // 'a' --> integer --> binary --> store

        // // Boolean --> true or false
        // boolean bool = false;

        // System.out.println(b + " , " + s + " , " + i + " , " + l); // 5 , 10 , 1000 , 123456789
        // System.out.println(f + " , " + d); // 10.54 , 12.23422
        // System.out.println(c); // a
        // System.out.println(bool); // false

        // // ---------------------------------------------------------------------------------------------------------------------------------------

        // // Implicit conversion
        // // (byte to int)
        // byte b = 30;
        // int i;
        // i = b;
        // System.out.println(i); // 30

        // // character to int
        // char c = 'a';
        // int i;
        // i = c;
        // System.out.println(i); // 97

        // // Explicit consversion
        // int i = 300;
        // byte b;
        // b = (byte) i;
        // System.out.println(b); // 300 % 256 = 44

        // // Truncating conversion
        // float f = 15.654f;
        // int i;
        // i = (int) f;
        // System.out.println(i); // 15


        // // Boolean to any data type 
        // // These conversions are not possible
        // // boolean bool = false;
        // // int i;
        // // i = bool;

        // byte b = 100;
        // b = (byte) (b*2);
        // System.out.println(b); // -56
        // // For 50 --> 50 * 2 = 100 --> 100 % 256 = 100
        // // For 100 --> 100 * 2 = 200 --> 200 % 256 = 200

        // byte b = 127;
        // b = (byte) (b+1);
        // System.out.println(b); // -128

        // // ---------------------------------------------------------------------------------------------------------------------------------------

        // // Operators In Java
        // // Arithmetic Operators --> +, -, *, /, %, +=, -=, *=, /=, %=, ++ , --
        // int a = 5;
        // int b = 10;

        // int c = a+b;
        // int d = a-b;
        // int e = a*b;
        // int f = a/b;
        // int g = a%b;

        // System.out.println(c + " , " + d + " , " + e + " , " + f + " , " + g); // 15 , -5 , 50 , 0 , 5

        // int h = a + 2;
        // //h = h + 2; // Since this is okay in CSE

        // // h += 2; // h = h + 2; // h = 9
        // // h -= 2; // h = h - 2; // 7
        // // h *= 3; // h = h * 3;
        // // h /= 5; // h = h / 5;
        // h %= 5; // h = h % 5;

        // System.out.println(h); 

        // int i = 6;
        // i++; // i = i + 1 --> i += 1; 7 
        // i--; // i = i - 1 --> i -= 1; 5 
        // System.out.println(i); 

        // // pre increment and post increment/decrement.

        // int j = 7;
        // j++;  //postfix increment
        // ++j; // prefix increment
        
        // // j = 9
        // int k = j++; // k = j; j = j + 1;
        // System.out.println(j + " , " + k); // 10, 9

        // int l = ++j; // l = j + 1;

        // System.out.println(j + " , " + l); // 11, 11

        // // ---------------------------------------------------------------------------------------------------------------------------------------

        // // Relational Operators --> <, >, <=, >=, ==, !=
        // int a = 10;
        // int b = 10;

        // boolean c = (a == b);
        // System.out.println(c); // true 

        // boolean d = (a != b);
        // System.out.println(d); // false

        // boolean e = (a < b);
        // System.out.println(e); // false

        // boolean f = (a <= b);
        // System.out.println(f); // true

        // // ---------------------------------------------------------------------------------------------------------------------------------------

        // // Bitwise Operators 

        // // operands --> byte, short, int, long
        // // and operator (&)
        // // or operator (|)
        // // xor (^)
        // // not (~)
        // // left shift (<<)
        // // right shift (>>)
        // // unsigned right shift (>>>)

        // int cc = 5 & 4;
        // System.out.println(cc); // 4



        // int a = 2; // 10 --> 00000000 00000000 00000000 00000010
        // int b = 3; // 11 --> 00000000 00000000 00000000 00000011
        // int c = a & b; // 10 --> 2
        // int d = a | b; // 11 --> 3
        // int e = a ^ b; // 01 --> 1
        // int f = ~a; // 11111111 11111111 11111111 11111101 --> -3

        // System.out.println(c + " , " + d + " , " + e + " , " + f);

        // // Shift operations
        // int g = 1; //   00000000 00000000 00000000 00000001 --> 1
        // g = g << 33; // g = g << 33 == g << 1 

        // // Right shift (>>) (>>>) 
        // byte h = 1; // 00000001
        // h = (byte)(h << 1); // 00000010 --> 2

        // System.out.println(g);
        // System.out.println(h);

        // // logical operator 
        // int a = 5;
        // int b = 10;
        // int c = 15;

        // // boolean d = (a<b) && (b<c);
        // // System.out.println(d); // true

        // boolean d = (a<b) || (b<c);
        // System.out.println(d); // true

        // // ---------------------------------------------------------------------------------------------------------------------------------------

        

    }  
}
