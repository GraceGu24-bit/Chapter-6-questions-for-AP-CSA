
/**
 * Write a description of class PPAP here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class PPAP
{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Please enter a line that follows the pattern of the first and third lines of the PPAP song: ");
        String str = in.nextLine();
        System.out.println(ppap(str));
        
    }
    
    public static String ppap(String str){
        String nub = str.substring(9);
        String obj1 = nub.substring(0, nub.indexOf(","));
        String obj2 = nub.substring(nub.lastIndexOf(" ")+1);
        
        return "Uh! " + obj2.substring(0,1).toUpperCase() + obj2.substring(1) + " " + obj1;
    }
}