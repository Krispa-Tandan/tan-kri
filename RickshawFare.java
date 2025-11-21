import java.util.Scanner;

/**
 * Display the total fare
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RickshawFare
{
    public static void main(String[] args){
    
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the distance travelled: ");
        int d = scan.nextInt();
        
        System.out.println("Enter the time taken: ");
        int t = scan.nextInt();
        
        scan.nextLine();
        
        System.out.println("the customer is local?");
        boolean local = scan.nextBoolean();
        
        System.out.println("it is day time?");
        boolean day = scan.nextBoolean();
        
        int kilocharge = (d >= 1)? (20 * d) : 15 ; 
        // Rs. 20 per kilo meter
        // Rs. 15 basefare
        
        int minutecharge = t * 5; // Rs. 5 per minute
        
        int charge = kilocharge + minutecharge; 
        
        float discount = (local == true)? 10 : 0;
        float nightcharge = (day == false)? 30 : 0;
        
        float discountamount = (discount/100) * charge; //discounts for local
        float afterdiscount = charge - discountamount;
        
        float total = afterdiscount + nightcharge; //total fee
        
        System.out.println("total = Rs." + total); 
        
        
    }
}