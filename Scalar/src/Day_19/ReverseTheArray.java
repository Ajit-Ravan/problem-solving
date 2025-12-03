package Day_19;

import java.util.Arrays;

public class ReverseTheArray {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8,9};
        System.out.println("ReverseTheArray.main : " + Arrays.toString(revArray(arr)));

    }

    private static int [] revArray(int[] arr) {
        int i=0;
        int j= arr.length-1;
        while(i<j){
            swap(i,j,arr);
            i++;
            j--;
        }
        return arr;
    }

    private static void swap(int i, int j, int[] arr) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

}
