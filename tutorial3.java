
/**
 * Write a description of class tutorial3 here.
 *
 * @author Krispa
   * @version v1.0
 */
public class tutorial3
{
    short age;// instance variable
    static int qty;// static variable
    public static void main(String[] args){
        short n1=19; // local variable
        System.out.println(n1);
        //Implicit Typecasting
        float F=n1;
        System.out.println(F);
        //Explicit Typecasting
        double db= 23.9;
        int itr= (int)db;
        System.out.println(itr);
        
        //Finding min, max, size and bytes
        System.out.println(Byte.MAX_VALUE);// returns max value
        System.out.println(Byte.MIN_VALUE);// returns min value
        System.out.println(Byte.SIZE);//returns bits
        System.out.println(Byte.BYTES);//returns Bytes
        
        //Escape Sequence
        System.out.println("Hello\nWorld");// new line
        System.out.println("Hamro\tNepal");//tab
        System.out.println("He said \" Hi \" "); // Quotation
        
        //Unicode Escape
        System.out.println("\u2746");
        
        
    }
}