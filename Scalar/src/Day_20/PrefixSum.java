package Day_20;

public class PrefixSum {
    static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8};

        int [] result = prefixSum(arr);

        for(int val :result){
            System.out.println(val + ": ");
        }
    }

    private static int[] prefixSum(int[] arr) {
        int [] pf = new int[arr.length];

        pf[0] = arr[0];
        for(int i=1;i<arr.length;i++){
            pf[i] = pf[i-1] + arr[i];
        }
        return pf;
    }
}
