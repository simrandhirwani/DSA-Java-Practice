import java.util.*;

public class graphs {
    //adjacency list 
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

    public static void bfs(ArrayList<edge> [] graph){ //O(v+s) is tc for adjacency list
        Queue<Integer> q = new LinkedList<>();
        boolean vis [] = new boolean[graph.length];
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

    public static void dfs(ArrayList<edge> [] graph, int curr, boolean vis[]){
        // visit
        System.out.println(curr+" ");
        vis[curr] = true;

        for(int i = 0;i<graph[curr].size();i++){
            edge e = graph[curr].get(i);
            if(!vis[e.dest]){
                dfs(graph,e.dest,vis);
            }
        }
    }

    //src to dest -- O(v+e)
    public static boolean haspath(ArrayList<edge>[] graph, int src, int dest, boolean visited[]){
        if(src==dest){
            return true;
        }

        for(int i = 0;i<graph[src].size();i++){
            edge e = graph[src].get(i);
            //e.dest = neighbour
            if(!visited[e.dest] && haspath(graph, e.dest, dest, visited)){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {

        //creation of the graph
        int v = 5;
        ArrayList<edge>[] graph = new ArrayList[v]; //null values are stored -> empty arraylist create

        for(int i=0;i<v;i++){
            graph[i] = new ArrayList<>();
        }
        // = vertex
        graph[0].add(new edge(0, 1, 5));

        //1 vertex
        graph[1].add(new edge(1, 0, 5));
        graph[1].add(new edge(1, 2, 1));
        graph[1].add(new edge(1, 3, 3));

        //2 vertex
        graph[2].add(new edge(2, 1, 1));
        graph[2].add(new edge(2, 3, 1));
        graph[2].add(new edge(2, 4, 4));

        //3 vertex
        graph[3].add(new edge(3, 4, 3));
        graph[3].add(new edge(3, 2, 1));

        //4 vertex
        graph[4].add(new edge(4, 2, 2));

        //2's neighbours
        for(int i = 0;i<graph[2].size();i++){
            edge e = graph[2].get(i);
            System.out.println(e.dest);
        }
    }
}
