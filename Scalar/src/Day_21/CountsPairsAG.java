package Day_21;


/*
* given a char []calculate the no. of pairs i,j such that i<j and s[i] =='a' and s[j]=='g'
* all characters are lowercase */
// [a,d,g,a,g,a,g,f,g]
public class CountsPairsAG {
    public static void main (String [] args){
        char []ch ={'a','d','g','a','g','a','g','g','g'};
        int result = countPairs(ch);
        System.out.println(result);
    }

    private static int countPairs(char[] ch) {
        int [] sfxCount = suffixCount(ch);
        int count =0;
        int n = ch.length;

        for(int i=0;i<n-1;i++){
            if(ch[i]=='a'){
                count = count + sfxCount[i+1];
            }
        }
        return count;
    }

    private static int[] suffixCount(char[] ch) {
        int n = ch.length;
        int[] suffix = new int[n];

        // Count 'g's, not store characters
        suffix[n - 1] = (ch[n - 1] == 'g') ? 1 : 0;

        for (int i = n - 2; i >= 0; i--) {
            // Count if current char is 'g', plus all 'g's after it
            suffix[i] = suffix[i + 1] + ((ch[i] == 'g') ? 1 : 0);
        }
        return suffix;
    }


}
