import java.util.Scanner;

/**
 * Write a description of class week2 here.
 *
 * @author Krispa
 * @version v1.0
 */
public class week2
{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        /*System.out.println("Enter first number:");
        int FirstNum= scan.nextInt();
        scan.nextLine();
        System.out.println("Enter second number:");
        double SecondNum = scan.nextDouble();
        System.out.println("My first number is:" + FirstNum +" and my second number is:"+ SecondNum);
        */
        
        System.out.println("Enter your age:");
        int Age= scan.nextInt();
        
        String Isvalid = (Age>=18)? "Driving is allowed": "Driving isn't allowed";
        System.out.println(Isvalid);
    }
}