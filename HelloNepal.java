
/**
 * Write a description of class HelloNepal here.
 *
 * @author Krispa
 * @version v1.0
 */
public class HelloNepal
{
    public static void main(String[]args){
    String name="Krispa";
    int age= 19;
    double weight=75.5;
    
    System.out.println("My name is: "+ name + " And, my age is: "+ age);
    
    int a=10;
    int b=15;
    int c=3;
    
    int add = a + b;
    int sub = b - a;
    int multi = a * b;
    int div = b / c;
    int rem = a % c;
    
    System.out.println("addition:" + add +   " subtraction: " + sub +   " multiplication: " + multi +   " division: " + div +  " remainder: " + rem);

    
    System.out.println(a == b); // false
    System.out.println(a != b); // true
    
    System.out.println(a > b); 
    System.out.println(a < b);
    
    System.out.println(a >= b);
    System.out.println(a <= b);
    
    int h=1;
    
    System.out.println(h); //h=1
    System.out.println(++h); //h = 2, ++h = 2
    
    System.out.println(h); //h = 2
    System.out.println(h++); //h = 3, h++ = 2
    System.out.println(h); //h= 3
    
    
}
}