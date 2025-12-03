package Day_19;

//count no. of elements atleast 1 element greater than itself
//arr [7] = {-3,-2,6,8 4,8,5}

public class AtleastOneElementGreater {
    public static void main (String [] args){
        int [] arr = {-3,-2,6,8,4,8,5};

        System.out.println(findCount(arr));



    }

    private static int findCount(int[] arr) {
        //find max first
        int max = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }

        //count max occurence
        int count =0;
        for(int i=0;i<arr.length;i++){
            if(max == arr[i]){
                count++;
            }
        }
        return arr.length-count;
    }
}
