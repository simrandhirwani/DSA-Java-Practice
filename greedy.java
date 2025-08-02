import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class greedy {
    

    //fractional knapsack
    
    // public static void main(String[] args) {
    //     int start[]={1,3,0,5,8,5};
    //     int end[]={2,4,6,7,9,9}; //emd time basis sorted act

    //     int maxact = 0;
    //     ArrayList<Integer>ans = new ArrayList<>();

    //     //1st activity
    //     maxact = 1;
    //     ans.add(0);
    //     int lastend= end[0];

    //     for(int i = 0;i<end.length;i++){
    //         if(start[i]>=lastend){
    //             //activity select
    //             maxact++;
    //             ans.add(i);
    //             lastend=end[i];
    //         }
    //     }
    //     System.out.println("max act"+maxact);
    //     for(int i = 0;i<ans.size();i++){
    //         System.out.println("A"+ans.get(i));
    //     }
    // }

    //indian coins problem

    // public static void main(String[] args) {
    //     Integer coins[]={1,2,5,10,20,50,100,500,2000};

    //     Arrays.sort(coins,Comparator.reverseOrder());

    //     int countcoins = 0;
    //     int amount = 590;
    //     ArrayList<Integer> ans = new ArrayList<>();

    //     for(int i = 0;i<coins.length;i++){
    //         if(coins[i]<=amount){
    //             while(coins[i]<=amount){
    //                 countcoins++;
    //                 ans.add(coins[i]);
    //                 amount -= coins[i];
    //             }
    //         }
    //     }
    //     System.out.println(countcoins);
    // }
     static class job{
            int deadline;
            int profit;
            int id;

            public job(int i,int d,int p){
                id = i;
                deadline=d;
                profit=p;
            }
        }
    public static void main(String[] args) {
        int jobInfo[][] = {{4,20},{1,10},{1,40},{1,30}};
        job jobs []=new job[jobInfo.length];

        ArrayList<job> job = new ArrayList<>();

        for(int i = 0;i<jobs.length;i++){
            jobs[i]=new job(i, jobInfo[i][0], jobInfo[i][1]);
        }

        Collections.sort(job,(a,b) -> b.profit - a.profit); //descending order sort by profit


    }
}
