class Solution {

    private static final int MOD = 1000000007;

 

    // Function to count paths between two vertices in a directed acyclic graph

    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {

        int V = adj.size();

        // dp[i] stores the number of paths from vertex i to destination v

        int[] dp = new int[V];

        Arrays.fill(dp, -1);

        

        return dfs(u, v, adj, dp);

    }

 

    private int dfs(int curr, int dest, ArrayList<ArrayList<Integer>> adj, int[] dp) {

        // Base case: reached the destination vertex

        if (curr == dest) {

            return 1;

        }

        

        // Return the already computed result if visited before

        if (dp[curr] != -1) {

            return dp[curr];

        }

        

        long totalPaths = 0;

        

        // Explore all directed neighbors

        for (int neighbor : adj.get(curr)) {

            totalPaths = (totalPaths + dfs(neighbor, dest, adj, dp)) % MOD;

        }

        

        // Memoize and return the result

        return dp[curr] = (int) totalPaths;

    }

}