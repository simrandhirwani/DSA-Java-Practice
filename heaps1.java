import java.util.PriorityQueue;

public class heaps1 {
    
    static class point implements Comparable<point>{
        int x;
        int y;
        int distsq;
        int idx;

        public point(int x,int y, int distsq,int idx){
            this.x = x;
            this.y = y;
            this.distsq = distsq;
            this.idx = idx;
        }

        @Override
        public int compareTo(point p2){
            return this.distsq - p2.distsq;
        }
    }
    public static void main(String[] args) {
        int pts[][] = {{3,3},{5,-1},{-2,4}};
        int k = 2;

        PriorityQueue<point> pq = new PriorityQueue<>();
        for(int i = 0;i<pts.length;i++){
            int distsq = pts[i][0]*pts[i][0] + pts[i][1]*pts[i][1];
            pq.add(new point(pts[i][0], pts[i][1], distsq,i));
        }

        //nearest k cars
        for(int i = 0;i<k;i++){
            System.out.println("C"+pq.remove().idx);
        }
    }
}


//min ropes question-------------------------------------------------------------------------------------

// int ropes[] = {2,3,3,4,6};

// PriorityQueue<Integer> pq = new PriorityQueue<>();
// for(int i = 0;i<ropes.length;i++){
//     pq.add(ropes[i]);
// }

// int cost =0
// while(pq.size()>1){
//     int min = pq.remove();
//     int min2 = pq.remove();
//     cost += min+ min2;
//     pq.add(min+min2);
// }
// System.out.println(cost);

// ------------------------------------------------------------------

//weakest soldier question
// static class row implements Comparable<row>{
//     int soldiers;
//     int idx;

//     public row(int soldiers,int idx){
//         this.soldiers = soldiers;
//         this.idx = idx;
//     }

//     @Override
//     public int compareTo(Row 2){
//         if(this.soldiers == r2.soldiers){
//             return this.idx - r2.idx;
//         }else{
//             return this.soldiers - r2.soldiers;
//         }
//     }
// }

// public static void main(String[] args) {
//     int army[][]= {{1,0,0,0},
//                     {1,1,1,1},
//                     {1,0,0,0}};

//     int k = 2;

//     PriorityQueue<row>pq = new PriorityQueue<>();

//     for(int i = 0;i<army.length;i++){
//         int count = 0;
//         for(int j = 0;j<army[0].length;j++){
//             count += army[i][j] == 1? 1:0;
//         }
//         pq.add(new row(count, i));
//     }

//     for(int i = 0;i<k;i++){
//         System.out.println("R"+pq.remove().idx);
//     }
// }

//sliding window technique is important ques here:) to code