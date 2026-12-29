class Solution {
    /**
    
        try bfs and back tracking 
     */

    public boolean bfs(int[][] graph, boolean[] safes, boolean[] visited, int node) {
        if(safes[node])
            return true;
        if(visited[node])
            return false;
        visited[node] = true;
        // a node is safe if all it's connections is safe
        // check for adjacent connections
        for(int i = 0; i < graph[node].length; i++) {
            boolean isSafe = bfs(graph, safes, visited, graph[node][i]);
            if(!isSafe) {
                safes[node] = false;
                return false;
            }
        }
        // if true then set node as safe
        safes[node] = true;
        return true;
    }
    public List<Integer> eventualSafeNodes(int[][] graph) {
        // get terminal node array 
        // build a bfs traversal function

        // write condition and update safe and terminal node
        int len = graph.length;
        boolean[] safes = new boolean[len];
        boolean[] visited = new boolean[len];
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i < len; i++) {
            if(graph[i].length == 0) {
                safes[i] = true;
                visited[i] = true;
            }
        }

        for(int i = 0; i < len; i++) {
                boolean isSafe = bfs(graph, safes, visited, i);
                if(isSafe)
                    list.add(i);
            

        }
        return list;
    }
}