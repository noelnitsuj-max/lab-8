import java.util.Scanner;
/**
 * This program creates the UI to test the CarpetCost class.
 *
 * @author Justin Leon
 * @version v1.0
 * @since 11/30/2025
 */
public class CarpetCostDemo
{
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        double len = 0;
        double wid = 0;
        String name = "";
        double costPer = 0;
        System.out.print("Enter Room Name: ");
        name = scan.nextLine();
        System.out.println();
        System.out.print("Enter room length: ");
        len = scan.nextDouble();
        System.out.println();
        System.out.print("Enter room width: ");
        wid = scan.nextDouble();
        System.out.println();
        System.out.print("Enter cost per square foot: ");
        costPer = scan.nextDouble();
        System.out.println();
        RoomSize temp = new RoomSize(name, len, wid);
        CarpetCost cost = new CarpetCost(temp, costPer);
        System.out.println(cost.toString());
        
        
        
    }
        
}