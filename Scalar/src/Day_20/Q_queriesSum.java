package Day_20;
// for each query calculate sum of all elements in given range
//Queries
//Q = B
//L <= R
//4   8
//3   7
//1   3
//0   4
//6   9
//7   7
public class Q_queriesSum {

    public static void main(String[] args) {

        int [][] Queries = {{4,8},{3,7},{1,3},{0,4},{6,9},{7,7}};
        int [] arr = {-3,6,2,4,5,2,8,-9,3,1};


        sumQuery(Queries,arr);
    }

    public static void sumQuery(int[][] queries, int[] arr) {
        //first we need to calculate the prefix sum so we can solve this using prefix sum
        int [] resultPf = prefixSum(arr);

        for(int i=0;i< queries.length;i++){
            int L = queries[i][0];
            int R = queries[i][1];
            if(L > 0){
            int sum = resultPf[R] - resultPf[L-1];
            System.out.println("sum : "+sum);
            }else {
                System.out.println("sum : "+resultPf[R]);
            }
        }
    }

    private static int[] prefixSum(int[] arr) {
        int [] pf = new int [arr.length];
        pf[0] = arr[0];

        for(int i=1;i<arr.length;i++){
            pf[i] = pf[i-1] + arr[i];
        }
        return  pf;
    }
}
