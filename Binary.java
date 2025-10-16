
/**
 * Write a description of class Binary here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class Binary
{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Please enter a base 10 integer for me to turn into a binary number");
        int num = in.nextInt();
        
        System.out.println("This is your binary number: " + convertToBinary(num));
        
    }
    
    public static String convertToBinary(int num){
        int temp = num;
        String bin = "";
        boolean done = false;
        while(temp>0){
            if(temp%2==1){
              bin = "1" + bin;                
            }else{
              bin = "0" + bin; 
            }
            
            temp/=2;
        }
        
        return bin;
    }
}