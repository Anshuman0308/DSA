class Solution { 
    int cS = -1;
    private void dfs( int src, boolean[] vst, List<Integer>[] adjList,int[] parent){
        vst[src] = true;
        for( int adj: adjList[src]){
            if(!vst[adj] ){
                parent[adj] = src;
                dfs(adj, vst, adjList, parent);

            } else if( adj != parent[src] && cS == -1){
                cS = adj;
                parent[adj] = src;
            }
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        int N  = edges.length;
        boolean[] vst = new boolean[N];
        int[] parent = new int[N];
        Arrays.fill(parent,-1);

        List<Integer>[]  adjList = new ArrayList[N];
        for( int i =0; i< N; i++){
            adjList[i] = new ArrayList<>();

        }
        for( int[] edge : edges){
            adjList[edge[0] -1].add(edge[1] -1);
            adjList[edge[1] -1].add(edge[0] -1);

        }
        dfs(0, vst, adjList, parent);
        Map<Integer, Integer> cN = new HashMap<>();
        int node = cS;
        do{
            cN.put(node,1);
            node = parent[node];



        }while(node != cS);

        for( int i = edges.length -1; i>= 0; i--){
            if(
            cN.containsKey(edges[i][0] -1) &&
            cN.containsKey(edges[i][1] -1)
            ){
                return edges[i];

            }
        }
        return new int[] {};
    }
}