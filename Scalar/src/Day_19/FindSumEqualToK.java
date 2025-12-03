package Day_19;

public class FindSumEqualToK {

    public static void main (String [] args){
        int [] arr = {3,-2,1,4,3,6,8};
        int k = 10;
        System.out.println(FindIsEqualToK(arr,k));

    }

    private static boolean FindIsEqualToK(int[] arr,int k) {

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==k){
                    return true;
                }
            }
        }
        return false;
    }

}
