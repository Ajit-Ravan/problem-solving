package Day_20;

// Equilibrium index
//sum of all the elements befor i'th index == sum of all the elements after i'th index
//  Left  = sum[0,i-1]                              Right = sum[i+1,N-1]
//ex.     [1 2 3 2 1]   ---> 3 is equilibrium index

//Optimal approach
//first find total sum of array
// we can create prefix array
// left sum = pf[i-1]
//right sum = total sum - pf[i]

//then compare if leftsum == rightsum then it is equilibrium index

public class Equilibrium_Index {
    public static void main(String[] args) {

        int [] arr = {-7,1,5,2,-4,3,0};

        int count = 0;
        int [] pf = prefixSum(arr);
        int totalSum = pf[arr.length-1];

        for(int i=0;i<arr.length;i++){
            int leftSum = (i == 0) ? 0 : pf[i - 1];
            int rightSum = totalSum - pf[i];
            if( leftSum == rightSum){
                count++;
            }
        }

        System.out.println(count);

    }

    public static int[] prefixSum(int [] arr){
        int [] pf = new int[arr.length];
        pf[0] = arr[0];
        for(int i=1;i<arr.length;i++){
            pf[i]=pf[i-1]+arr[i];
        }
        return pf;
    }
}
