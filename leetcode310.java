import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class leetcode310 {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<Integer> ans = new ArrayList<>();
        if(n ==1){
            ans.add(0);
            return ans;
        }
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i = 0 ;i<n ; i++){
            graph.add(new ArrayList<>());
        }
        for(int []e:edges){
            int u = e[0];
            int v = e[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        // calcuLTE DEGEREE
        int[] degree = new int[n];
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0 ;i<n ; i++){
            degree[i] = graph.get(i).size();
            if(degree[i] ==1){
                q.add(i);
            }
        }
        int remain = n;
        while(remain>2){
            int size = q.size();
            remain -= size;
            for(int i = 0 ; i<size ; i++){
                int node = q.remove();
                for(int neigh : graph.get(node)){
                    degree[neigh]--;
                    if(degree[neigh]==1){
                        q.add(neigh);
                    }
                }
            }
        }
        while(!q.isEmpty()){
            ans.add(q.remove());
        }
        return ans;
    }

}
//vvcnb

