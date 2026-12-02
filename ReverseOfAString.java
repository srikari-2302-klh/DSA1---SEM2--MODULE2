package MODULE2;
public class ReverseOfAString {
    static String reverse(String s){
        if(s.length() <= 1){
            return s;
        }
        return reverse(s.substring(1)) + s.charAt(0);
    }

    public static void main(String[] args){
        String s = "Java";
        System.out.println(reverse(s));
    }
}
