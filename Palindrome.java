
/**
 * Write a description of class Palindrome here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class Palindrome
{
    public static void main(String[] args){
        Scanner in  = new Scanner(System.in);
        System.out.print("Please enter something: ");
        String s = in.nextLine();
        
        if(isPalindrome(s)){
            System.out.println("This is a palindrome.");
        }else{
            System.out.println("This is NOT a palindrome.");
        }
        
    }
    
    public static boolean isPalindrome(String str){
        String nonLetters = ",.:;()[]{}!@#$%^&?* ";
        String s = "";
        for(int i = 0; i<str.length(); i++){
            if(!nonLetters.contains(str.substring(i, i+1))){
                s = s + str.substring(i, i+1);
            }
        }
        
        s = s.toLowerCase();
        
        for(int i = 0; i<s.length()/2; i++){
            if(s.charAt(i) != s.charAt(s.length()-1-i)){
                return false;
            }
        }
        
        return true;
    }
}