import java.util.Scanner;

/**
 * display report of the medicines
 *
 * @author Krispa
 * @version v1.0
 */
public class MedicinePasal
{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter price of the medicine");
        int MedicinePrice = scan.nextInt();
        
        scan.nextLine();
        
        System.out.println("Enter medicine name:");
        String MedicineName = scan.nextLine();
        
        System.out.println("Enter quantity per box");
        int MedicineQuantity = scan.nextInt();
        
        System.out.println("Name of the Medicine:" + MedicineName);
        System.out.println("Price of the Medicine:" + MedicinePrice);
        System.out.println("Quantiy of the Medicine:" + MedicineQuantity);
        
        
        
    }
}