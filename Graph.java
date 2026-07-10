import java.util.*;
import java.util.Queue;
public class Graph{
    static void bf(ArrayList<ArrayList<Integer>> graph,int start){
        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        visited[start]=true;
        while(!q.isEmpty()){
            int a = q.poll();
            System.out.print(a+"->");
            for(int i:graph.get(a)){
                if(!visited[i]){
                    q.add(i);
                    visited[i]=true;
                }
            }
        }
    }
    public static void main(String args[]){
        int V  =4;
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i=0;i<V;i++){
            graph.add(new ArrayList<>());
        }
        graph.get(0).add(1);
        graph.get(0).add(2);

        graph.get(1).add(0);
        graph.get(1).add(2);

        graph.get(2).add(0);
        graph.get(2).add(1);
        graph.get(2).add(3);

        graph.get(3).add(2);

        bf(graph,0);
    }
}