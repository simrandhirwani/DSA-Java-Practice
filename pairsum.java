import java.util.ArrayList;

public class pairsum {

    public static boolean pairsum1(ArrayList<Integer>list,int target){
        for(int i = 0;i<list.size();i++){
            for(int j = i+1;j<list.size();j++){
                if(list.get(i)+list.get(j)==target){
                    return true;
                }
            }
        }
        return false;
    }

    //optimised approach of 2 pointer -->O(n) is the time complexity 
    public static boolean pairsum11(ArrayList<Integer>list,int target){
        int lp = 0;
        int rp = list.size()-1;
        int sum = 0;
        while(lp!=rp){
        if(list.get(lp)+list.get(rp)==target){
            return true;
        }
        else{
            sum = list.get(lp)+list.get(rp);
            if(sum>target){
                rp--;
            }
            else{
                lp++;
            }
        }
    }
        return false;
    }

    //pair sum 2 is same problem with a rotated array
    //most imp part is lp = (lp+1)%n and rp = (rp-n-1)%nz
    
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        int target = 5;
        System.out.println(pairsum11(list, target));
    }
}
