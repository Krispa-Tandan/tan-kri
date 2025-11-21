

/**
 * Demonstrates all major types of operators in java
 *
 * @author Krispa
 * @version v1.0
 */
public class MathOperations
{
    public static void main(String[] args){
        
        System.out.println("Arithmetic Operators:");
        int a= 15, b= 10; //assignment
        int c= a+b; //arithmetic
        int d= a-b; 
        int e= a*b;
        int f= a/b;
        int g= a%b;
        System.out.println("ADD="+c+"\nSUB="+d+"\nMULTI="+e+"\nDIV="+f+"\nREM="+g);
        
        int h = ++a;
        System.out.println("a=" + a + "++a=" + h);
        int i = a++;
        System.out.println("a=" + a + "a++=" + i);
        
        //relational
        System.out.println(a==b);
        System.out.println(a!=b);
        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println("");
        
        //logical
        System.out.println("Logical Operators:");
        boolean j= true;
        boolean k= false;
        boolean and = j && k;
        boolean or = j||k;
        boolean not = !j;
        System.out.println("and operation:" + and);
        System.out.println("or operation:" + or);
        System.out.println("not operation:" + not);
        
        //ternary
        String result = ( a > b)? "a is greater than b" : " a is less than b"; 
        
       
      
       
    
        
        
        
        
        
        
    }
}