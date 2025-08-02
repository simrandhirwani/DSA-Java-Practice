import java.util.ArrayList;
public class arraylist {
    
    public static void main(String[] args) {
        //vectors in c++ --> same as arraylist in java
        //Classname objectname = new classname()
        ArrayList<Integer> list= new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5); //-->O(1) tc
        ///reverse of an arraylist
        for(int i = list.size()-1;i>=0;i--){
            System.out.println(list.get(i)+" ");
        }
        System.out.println();
    }
}
