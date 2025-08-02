import java.util.ArrayList;
import java.util.PriorityQueue;

public class heaps {
    // static class Student implements Comparable<Student>{
    //     String name;
    //     int rank;
    

    // public Student(String name, int rank){
    //     this.name = name;
    //     this.rank = rank;

    // }

    // @Override
    // public int compareTo(Student s2){
    //     return this.rank - s2.rank;
    // }
    // }
    // public static void main(String[] args) {
    //     PriorityQueue<Student> pq = new PriorityQueue<>();
    //     pq.add(new Student("A", 2));
    //     pq.add(new Student("B", 5));

    // }

    static class heap{
        ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data){
            //add at last idx
            arr.add(data);

            int x = arr.size()-1; //child idx
            int par = (x-1)/2; //parent idx

            while(arr.get(x)< arr.get(par)){
                //swap
                int temp = arr.get(x);
                arr.set(x,arr.get(par));
                arr.set(par,temp);

                x = par;
                par = (x-1) /2;
            }
        }

        public int peek(){
            return arr.get(0);
        }

        private void heapify(int i ){
            int left = 2*i +1;
            int right = 2*i+2;
            int minIdx = i;

            if(left<arr.size() && arr.get(minIdx)> arr.get(left)){
                minIdx =left;
            }

            if(right <arr.size() &&  arr.get(minIdx)>arr.get(right)){
                minIdx = right;
            }

            if (minIdx != i){
                //swap
                int temp = arr.get(i);
                arr.set(i,arr.get(minIdx));
                arr.set((minIdx), temp);

                heapify(minIdx);
            }

        }

        public int remove(){
            int data = arr.get(0);

            //step 1 swap first and last
            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1,temp);

            //step 2 delete the last
            arr.remove(arr.size()-1);

            //step 3 heapify
            heapify(0);
            return data;
        }
        public static void main(String[] args) {
            
        }

    }
}
