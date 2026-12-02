package MODULE2;

import java.util.ArrayList;
import java.util.List;
public record Permutations() {
    static void perm(String s, String cur, List<String> res){
        if(s.isEmpty()){
            res.add(cur);
            return;
        }
        for(int i =0; i<s.length(); i++){
            

            String remaining = s.substring(0, i) + s.substring(i +1);

            perm(remaining, cur + s.charAt(i), res);
        }
    } 

    public static void main(String[] args){
        String in = "abcdef";
        List<String> res = new ArrayList<>();
        perm(in, "", res);
        System.out.println(res);
    }
}
