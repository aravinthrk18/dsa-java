// LEETCODE - 1971

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        
            List<List<Integer>> graph = new ArrayList<>();
            
            for(int i=0;i<n;i++){
                graph.add(new ArrayList<>());
            }

        
        Queue<Integer> q = new LinkedList<>();
        for(int [] edge : edges){
            int u=edge[0];
            int v=edge[1];
            

            graph.get(u).add(v);
            graph.get(v).add(u);

        }
        boolean[] visited=new boolean[n];
        q.offer(source);
        visited[source]=true;

        while(!q.isEmpty()){
            int node=q.poll();

            if(node==destination){
                return true;
            }

            for(int neighbours : graph.get(node)){

            if(!visited[neighbours]){
                visited[neighbours]=true;
                q.offer(neighbours);

            }

        }
        }

        return false;




    }
}
