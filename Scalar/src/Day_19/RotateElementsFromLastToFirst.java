package Day_19;
//Rotate elements from last to first by k times

import java.util.Arrays;

public class RotateElementsFromLastToFirst {
    static void main(String[] args) {

        int [] arr = {3,-2,1,4,6,9,8};
        int k = 17;


        System.out.println("RotateElementsFromLastToFirst.main : "+ Arrays.toString(rotate(arr,k)));
    }

    public static int[] rotate(int [] arr, int k){
        int n = arr.length;

        if(k>n){
            k = k%n;
        }
        reverse(arr,0,n-1);
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        return arr;
    }
    private static void reverse(int[] arr, int i, int j ) {

       while(i<j){
           swap(i,j,arr);
           i++;
           j--;
       }
    }

    private static void swap(int i, int j, int[] arr) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
