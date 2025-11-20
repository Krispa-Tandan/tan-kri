import java.util.Scanner;

/**
 * Write a description of class WaterlevelMONITOR here.
 *
 * @author Krispa
 * @version v1.0
 */
public class WaterlevelMONITOR
{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the water level:");
        
        int Level = scan.nextInt();
        String Warning = (Level>=1000)? "Warning Water Level has reached 1000 L or more!" : "Status: Normal";
        System.out.println(Warning);
        
        
    }
}