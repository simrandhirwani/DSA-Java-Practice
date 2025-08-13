import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class graphsA {
    static class edge{
        int src;
        int dest;
        int wt;

        public edge(int s, int d, int w){
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    public static void bfs(ArrayList<edge>[]graph){
         boolean vis [] = new boolean[graph.length];
         for(int i = 0;i<graph.length;i++){
            if(!vis[i]){
                bfsUtil(graph, vis);
            }
         }
    }

    public static void bfsUtil(ArrayList<edge> [] graph,boolean vis[]){ //O(v+s) is tc for adjacency list
        Queue<Integer> q = new LinkedList<>();
       
        q.add(0); //source = 0

        while(!q.isEmpty()){
            int curr = q.remove();

            if(!vis[curr]){
                //visit curr
                System.out.println(curr+" ");
                vis[curr] = true;
                for(int i = 0;i<graph[curr].size();i++){
                    edge e = graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }
    }

    public static void dfs(ArrayList<edge>[] graph){
        boolean vis [] = new boolean[graph.length];
        for(int i = 0;i<graph.length;i++){
            dfsUtil(graph, i, vis);
        }
    }

    public static void dfsUtil(ArrayList<edge> [] graph, int curr, boolean vis[]){
        // visit
        System.out.println(curr+" ");
        vis[curr] = true;

        for(int i = 0;i<graph[curr].size();i++){
            edge e = graph[curr].get(i);
            if(!vis[e.dest]){
                dfsUtil(graph,e.dest,vis);
            }
        }
    }

    //cycle detection in a graph

    public static boolean detectcycle(ArrayList<edge>[] graph){
        boolean vis[] = new boolean[graph.length];
        for(int i = 0;i<graph.length;i++){
            if(!vis[i]){
                if(detectcycleUtil(graph,vis,i,-1)){
                    return true;
                }
                //detectcycleUtil(graph,vis,i,-1);
            }
        }
        return false;
    }

    public static boolean detectcycleUtil(ArrayList<edge>[] graph,boolean vis[],int curr,int par){
        vis[curr]=true;
        for(int i = 0;i<graph[curr].size();i++){
            edge e = graph[curr].get(i);
            //case 3
            if(!vis[e.dest] ){
                if( detectcycleUtil(graph, vis, e.dest, curr)){
                    return true;
                }
                return true;
            }
            //case 1
            else if(vis[e.dest] && e.dest !=par){
                return true;
            }
            //case 2 do nothing continue the loop
        }
        return false;
    }
//bipartite graphs
//graph coloring 0(v+e)

public static boolean isBipartite(ArrayList<edge>[]graph){
    int col [] = new int[graph.length];
    for(int i=0 ;i<col.length;i++){
        col[i] = -1; //no color
    }

    Queue<Integer> q = new LinkedList<>();
    
    for(int i = 0;i<graph.length;i++){
        if(col[i]==-1){
            //bfs
            q.add(i);
            col[i]=0; // yellow
            while(!q.isEmpty()){
                int curr = q.remove();
                for(int j = 0;j<graph[curr].size();j++){
                    edge e = graph[curr].get(j); //e.dest
                    if(col[e.dest]==-1){
                        int nextcol = col[curr] == 0? 1:0;
                        col[e.dest]=nextcol;
                        q.add(e.dest);

                    }else if(col[e.dest] == col[curr]){
                        return false; //not bipartite condition
                    }
                }
            }
        }
    }
    return true;

}// if graph doesnt have cycles it is by deafualt a bipartite graph

//cycle detection with dfs for directed graphs o(v+e)
public static boolean isCycle(ArrayList<edge>[] graph){
    boolean vis[] = new boolean[graph.length];
    boolean stack[] = new boolean[graph.length];

    for(int i = 0;i<graph.length;i++){
        if(!vis[i]){
            if(isCycleUtil(graph,i,vis,stack)){
                return true;
            }
        }
    }
    return false;
}
public static boolean isCycleUtil(ArrayList<edge>[] graph,int curr, boolean vis[],boolean stack[]){
    vis[curr] = true;
    stack[curr] = true;

    for(int i = 0;i<graph[curr].size();i++){
        edge e = graph[curr].get(i);
        if(stack[e.dest]){
            //cycle
            return true;
        }
        if(!vis[e.dest] && isCycleUtil(graph, e.dest, vis, stack)){
            return true;
        }
    }
    stack[curr] = false;
    return false;
}


    public static void main(String[] args) {
        
    }
}
