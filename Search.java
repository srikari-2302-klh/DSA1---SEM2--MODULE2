package MODULE2;

public class Search {
    static int search(int[] ar, int idx, int target){
        if(idx == ar.length){
            return -1;
        }

        if(ar[idx] == target){
            return idx;
        }
        return search(ar, idx+1, target);
    }

    public static void main(String[] args){
        int[] ar = {3,4,5,2,5,6};
        System.out.println("index of 5:"+search(ar, 0, 5));
    }
}
