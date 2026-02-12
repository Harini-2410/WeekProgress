public class Operators{
    public static void main(String[]args){
        //  1.Arthmetic operator
       // Def: Arithmetic operators are used to perform mathematical calculations on numeric values
    //    + - Addition
    //    - -Subtraction
    //    * -Multiplication
    //    / - Division returns Quotient as output
    //    % - Modulus return Remainder as output
    System.out.println(5+2);//7
    System.out.println(5-2);//3
    System.out.println(5*2);//10
    System.out.println(5/2);//2
    System.out.println(5%2);//1
    // *,/,% ==> higher precedence
    // +,- ==> lower precedence
    // Here evalution is left to right if precedence is same
    System.out.println(10+5*2);//20
    //  parenthese changes precedence
     System.out.println((10+5)*2);//30

    //  2. Increment and Decrement operators
    //  pre-increment:++a ==> increment first,then use
    //  post-increment:a++ ==>use first,then increment
    //  pre-decrement:--a ==>decrement first,then use
    //  post-decrement:a-- ==>use first,then decrement

     int a=5;
     System.out.println(++a);//6
     System.out.println(a++);//6
     System.out.println(a);//7
     System.out.println(--a);//6
     System.out.println(a--);//6
     System.out.println(a);//5

// 3.Relational Operators:
// Relational operators are used to compare two values.
// Result of every relational operation is a boolean (true or false).
// ==	Equal to
// !=	Not equal to
// >	Greater than	
// <	Less than	
// >=	Greater than or equal to	
// <=	Less than or equal to 
System.out.println(10 > 5); // true
System.out.println(7 < 3);  // false
System.out.println(8 == 8); // true
System.out.println(5 != 4); // true
// Chars are compared by Unicode/ASCII
System.out.println('A' == 65); // true
// Booleans cannot be compared with numbers
// System.out.println(true == 1); // Compile-time error

//4. Logical Operators

// Logical operators are used to combine boolean expressions.
// The result of a logical operation is always a boolean value (true or false).
// 1.Logical AND (&&): Returns true only when both operands are true
System.out.println(true && true);   // true
System.out.println(true && false);  // false

// 2.Logical OR (||): Returns true if at least one operand is true
System.out.println(true || false);  // true
System.out.println(false || false); // false

// 3.Logical NOT (!): Reverses the boolean value
System.out.println(!true);  // false
System.out.println(!false); // true

// Logical operators work only with boolean values
// System.out.println(10 && 20); //  Compile-time error
// && and || are short circuit operators
// precedence
// ! -->highest
// && ==>next
// || ==>lowest

// 5. Bitwise operators
// Bitwise operators work on bits (0 and 1)
// Mostly used in low-level programming, performance, flags, masking
// 1. Bitwise AND (&)

// True only if both bits are 1
int x = 5;   // 0101
int y = 3;   // 0011
System.out.println(x & y);

// 2. Bitwise OR (|)

// True if at least one bit is 1
System.out.println(x | y);

// Bitwise XOR (^)

// True if bits are different
System.out.println(x ^ y);

// 4. Bitwise NOT (~)

// 1 → 0, 0 → 1

// Result is -(n + 1)
System.out.println(~5);
//  output:-6

//  5. Left Shift (<<)

// Shifts bits to the left

// Multiply by 2 ^ n
System.out.println(5 << 1);

//  Formula: a << n = a × 2^n

// 6. Right Shift (>>)

// Shifts bits to the right
// Divide by 2^n
// Formula: a >> n = a / 2^n

System.out.println(20 >> 1);


// System.out.println("harini" + 10+20);


    }
}
