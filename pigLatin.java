
/**
 * Write a description of class pigLatin here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class pigLatin
{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Please enter something for me to translate into pig latin: ");
        String str = in.nextLine();
        System.out.println(pigLatin(str));
        
    }
    
    public static String pigLatin(String msg){
        int prev = 0;
        String str = "";
        for(int i = 0; i<msg.length(); i++){
            if(msg.charAt(i) == ' '){
                if(i-prev > 2){
                    str = str + msg.substring(prev+1, i) + msg.charAt(prev) + "ay" + " ";
                }else{
                    str = str + msg.substring(prev, i) + " ";
                }
                
                prev = i+1;
            }
        }
        
        int space = msg.lastIndexOf(" ");
        String lastWord = "";
        if(msg.length()-space > 2){ //maybe 
           str = str + msg.substring(space+2, msg.length()) + msg.charAt(space+1) + "ay";
        }else{
            str = str + msg.substring(space+1, msg.length());
        }
        
        return str;
    }
}