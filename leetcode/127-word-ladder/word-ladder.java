class Solution {
    /**
        dot hog cog hit lit
     */
    public int ladderLength(String b, String e, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        // apply bfs to visit all nodes 
        // init queue
        // array of distance of sequence 
        HashMap<String, Integer> dist = new HashMap<>();
        Queue<String> queue = new LinkedList<>();
        dist.put(b, 1);
        queue.add(b);

        while(!queue.isEmpty()) {
            String w = queue.remove();
            int seqLen = dist.get(w);
            if(w.equals(e)) {
                return seqLen;
            }
            // build combinations
            for(int i = 0; i < b.length(); i++) {
                for(char j = 'a'; j <= 'z'; j++) {
                    char[] cArr = w.toCharArray();
                    cArr[i] = j;
                    String nw = new String(cArr);
                    if(wordSet.contains(nw)) {
                        // add to dist map
                        if(dist.containsKey(nw)) {
                            continue;
                        }
                        dist.put(nw, seqLen + 1);
                        queue.add(nw);
                    }
                }
            }
        }
        return dist.getOrDefault(e, 0);
    }
}