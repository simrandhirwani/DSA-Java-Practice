import java.util.ArrayList;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

public class graphsB {
    //topological sorting only for directed acyclic graphs
    //dependency graphs
    static class edge{
        int src;
        int dest;
        int wt;

        public edge(int s, int d, int w){
            this.src = s;
            this.dest = d;
            //this.wt = w;
        }
    }

    // public static void topsort(ArrayList<edge>[] graph){
    //     boolean vis[]= new boolean[graph.length];
    //     Stack<Integer> s = new Stack<>();
    //     for(int i = 0;i<graph.length;i++){
    //         if(!vis[i]){
    //             topsortUtil(graph,i,vis,s);
    //         }
    //         while(!s.isEmpty()){
    //         System.out.println(s.pop()+" ");
    //     }
       
    //     }
    // }

    //     public static void topsortUtil(ArrayList<edge>[] graph,int curr, boolean vis[],Stack<Integer> s){
    //         vis[curr] = true;

    //         for(int i = 0;i<graph[curr].size();i++){
    //             edge e = graph[curr].get(i);
    //             if(!vis[e.dest]){
    //                 topsortUtil(graph,e.dest,vis,s);
    //             }
                   
    //         }
          
    //     } 
    
    public static void calcIndeg(ArrayList<edge> graph[],int indeg[]){
        for(int i = 0;i<graph.length;i++){
            int v = i;
            for(int j = 0;j<graph[v].size();j++){
                edge e = graph[v].get(j);
                indeg[e.dest]++;
            }     
       }
    }
    
    public static void topSort(ArrayList<edge> graph[]){
        int indeg[] = new int[graph.length];
        calcIndeg(graph, indeg);
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0;i<indeg.length;i++){
            if(indeg[i]==0){
                q.add(i);
            }
        }
        //bfs
        while(!q.isEmpty()){
            int curr = q.remove();
            System.out.println(curr+" ");

            for(int i = 0;i<graph[curr].size();i++){
                edge e = graph[curr].get(i);
                indeg[e.dest]--;

                if(indeg[e.dest]==0){
                    q.add(e.dest);
                 }
            }
        }
        System.out.println();
    }
    // all paths from source to target -- using dfs here

    public static void printallpath(ArrayList<edge> graph[],int src,int dest, String path){
        if(src==dest){
            System.out.println(path+dest);
            return;
        }

        for(int i = 0;i<graph[src].size();i++){
            edge e = graph[src].get(i);
            printallpath(graph, e.dest, dest, path+src);
        }
    }
    //dijkstra's algorithm

    static class pair implements Comparable<pair>{
        int n;
        int path;

        public pair(int n, int path){
            this.n = n;
            this.path = path;
        }

        @Override
        public int compareTo(pair p2){
            return this.path - p2.path; // path based sorting for pairs
        }
    }
    // greedy based algo and only for the positive vertices
    public static void dijkstra(ArrayList<edge> [] graph, int src){
        int dist[]= new int[graph.length];
        for(int i = 0;i<graph.length;i++){
            if(i!=src){
                dist[i] = Integer.MAX_VALUE;
            }
        }

        boolean vis[] = new boolean[graph.length];
        PriorityQueue<pair> pq= new PriorityQueue<>();
        pq.add(new pair(src, 0));

        //loop
        while(!pq.isEmpty()){
            pair curr = pq.remove();
            if(!vis[curr.n]){
                vis[curr.n]= true;

                //neighbours
                for(int i = 0;i<graph[curr.n].size();i++){
                    edge e = graph[curr.n].get(i);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;

                    if(dist[u]+wt<dist[v]){
                        dist[v]=dist[u]+wt;
                        pq.add(new pair(v,dist[v]));
                    }
                }
            }
        }
        //print all the shortst distances
        for(int i = 0;i<dist.length;i++){
            System.out.print(dist[i]+" ");
        }
        System.out.println();
    }
// bellman fords algorithm - based on dp and also works for the negative indices
    // this algo didnt work for the cycles with negative weughts overall of the loop - 0(v*e) is tc
    public static void bellmanford(ArrayList<edge> graph[],int src){
        int dist[]= new int[graph.length];
        for(int i = 0;i<dist.length;i++){
            if(i!=src){
                dist[i]=Integer.MAX_VALUE;
            }
        }
        //algo
        int V = graph.length;
        for(int i = 0;i<V-1;i++){
            //edges = o(e)
            for(int j = 0;j<graph.length;j++){
                for(int k = 0;k<graph[j].size();k++){
                    edge e = graph[j].get(k);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;
                    //relaxation

                    if(dist[u]!= Integer.MAX_VALUE && dist[u]+wt<dist[v]){
                        dist[v]=dist[u]+wt;
                    }
                }
            }
        }
        for(int i = 0;i<dist.length;i++){
            System.out.println(dist[i]+" ");
        }
        System.out.println();
    }
    // prims algorithm
    // static class pair implements Comparable<pair>{
    //     int v;
    //     int cost;

    //     public pair(int v, int c){
    //         this.v = v;
    //         this.cost = c;
    //     }
    //     @Override
    //     public int compareTo(pair p2){
    //         return this.cost- p2.cost;
    //     }
    // }

    // public static void prims(ArrayList<edge>graph[]){
    //     boolean vis[] = new boolean[graph.length];
    //     PriorityQueue<pair> pq= new PriorityQueue<>();
    //     pq.add(new pair(0, 0));
    //     int finalCost = 0;

    //     while(!pq.isEmpty()){
    //         pair curr = pq.remove();
    //         if(!vis[curr.v]){
    //             vis[curr.v]= true;
    //             int finalcost += curr.cost;

    //             for(int i = 0;i<graph[curr.v].size();i++){
    //                 edge e = graph[curr.v].get(i);
    //                 pq.add(new pair(e.dest, e.wt));
    //             }
    //         }
    //     }
    //     System.out.println(finalcost);
    // }

    // cheapest flights with k stops
    //using dijkstra algo
    
    public static void main(String[] args) {
        
    }
}
