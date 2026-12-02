package MODULE2;

public class LargestInArray {
    static int largest(int[] ar, int idx){
        if(idx == ar.length - 1){
            return ar[idx];
        }

        int res = largest(ar, idx + 1);

        if(ar[idx] > res){
            return ar[idx];
        }
        else{
            return res;
        }
    }

    public static void main(String[] args){
        int[] ar = {2,4,5,6,3,5,8};

        System.out.print("Largest: "+largest(ar, 0));
    }
}
