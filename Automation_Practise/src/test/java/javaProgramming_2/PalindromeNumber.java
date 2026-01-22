
package javaProgramming_2;
public class PalindromeNumber {
    public static void main(String[] args) {
        
        int num = 121;
        int org_Num = num;
        int rev = 0;
        
        while(num != 0) {
            rev = rev * 10 + num % 10;
            num = num / 10;
        }
        
        if(org_Num == rev) {
            System.out.println("Palindrom number");
        }
        else {
            System.out.println("Not Palindrom number");
        }
    }
}
