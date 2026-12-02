package MODULE2;

public class Palindrome {
    static boolean isPalindrome(String s){
        if(s.length() <= 1){
            return true;
        }
        char f = s.charAt(0);
        char l = s.charAt(s.length() - 1);

        if(f != l){
            return false;
        }
        return isPalindrome(s.substring(1, s.length()- 1));
    }
    public static void main(String[] args){
        System.out.println(isPalindrome("madam"));
    }
}
