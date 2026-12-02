package MODULE2;

import java.util.ArrayList;
import java.util.List;
public class Subsequences {
    static void subsequence(String s, String current, List<String> result){
        if(s.isEmpty()){
            result.add(current);
            return;
        }

        char f = s.charAt(0);
        String rest = s.substring(1);

        subsequence(rest, current + f, result);
        subsequence(rest, current, result);
    }

    public static void main(String[] args){
        String in = "abcd";
        List<String> result = new ArrayList<>();

        subsequence(in, "", result);

        System.out.println(result);
    } 
}
