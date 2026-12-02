package MODULE2;

public class SumOfElements {
    static int sum(int[] ar, int idx){
        if(idx == ar.length){
            return 0;
        }
        return ar[idx] + sum(ar, idx +1);
    }
    public static void main(String[] args){
        int[] ar = {2,4,6,3,5,6,};

        System.out.print("Sum: "+sum(ar, 0));
    }
}
