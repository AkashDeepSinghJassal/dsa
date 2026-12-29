class Solution {
    /**
    lets try using kahn alog queue BFS

        check for inorder and apply topo sort 

    
     */
    public int[] findOrder(int n, int[][] pre) {
        // initialize queue

        // find inorder array 

        // add nodes with 0 inorder value 

        // add adjacent nodes with inorder value - 1 == 0 ie 1 
        Queue<Integer> queue = new LinkedList<>();
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        int[] indegree = new int[n];
        for(int i = 0; i < pre.length; i++) {
            // add edge
            graph.get(pre[i][1]).add(pre[i][0]);
            indegree[pre[i][0]]++;
        }
        for(int i = 0; i < n; i++) {
            if(indegree[i] == 0) {
                queue.add(i);
            }
        }
        List<Integer> result = new ArrayList<>();
        while(!queue.isEmpty()) {
            int node = queue.remove();
            result.add(node);
            for(Integer adj : graph.get(node)) {
                if(--indegree[adj] == 0) {
                    queue.add(adj);
                }
            }

        }
        if(result.size() == n) {
            return result.stream().mapToInt(Integer::intValue).toArray();
        }
        return new int[]{};
    }
}