import java.util.Arrays;
import java.util.Comparator;

public class knapsack {
    

    // public static void main(String[] args) {
    //     int val[]={50,100,120};
    //     int weight[]={10,20,30};

    //     int w = 50;
    //     double ratio[][] = new double[val.length][2];
    //     ///0th col ->idx , 1st col --> ratio
    //     for(int i = 0;i<val.length;i++){
    //         ratio[i][0]=i;
    //         ratio[i][1]= val[i]/(double)weight[i];
    //     }
    //     //ascend order sorting
    //     Arrays.sort(ratio, Comparator.comparingDouble(o->o[1]));
    
    //     int capacity = 0;
    //     int finalval = 0;
    //     for(int i = ratio.length-1;i>=0;i--){
    //         int idx = (int)ratio[i][0];
    //         if(capacity>=weight[idx]){
    //             finalval+=val[idx];
    //             capacity-=weight[idx];
    //         }else{
    //             //include the fractional item
    //             finalval += (ratio[i][1]*capacity);
    //             capacity=0;
    //             break;
    //         }
    //     }
    // System.out.println(finalval);
    // }


    //min absolute difference pairs
    // public static void main(String[] args) {
    //     int A []= {1,2,3};
    //     int B[] = {2,1,3};

    //     Arrays.sort(A);
    //     Arrays.sort(B);

    //     int minDiff = 0;

    //     for(int i = 0;i<A.length;i++){
    //         minDiff += Math.abs(A[i]-B[i]);
    //     }
    //     System.out.println("min absolute diff of pairs = "+minDiff);
    //}

    //max length chain of pairs
    public static void main(String[] args) {
        int pairs[][]={{5,24},{39,60},{5,28},{27,40},{50,90}};

        Arrays.sort(pairs, Comparator.comparingDouble(o -> o[1]));

        int chainLen = 1;
        int chainend = pairs[0][1]; ///last selected pair end //chai end

        for(int i = 1;i<pairs.length;i++){
            if(pairs[i][0]>chainend){
                chainLen++;
                chainend = pairs[i][1];
            }
        }
        System.out.println("max len of chain is " +chainLen);





    }









}
