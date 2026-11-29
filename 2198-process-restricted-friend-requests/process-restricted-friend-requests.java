class Solution {
    class DSU {
        int[] parent;
        int[] rank;

        public DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // Path compression
            }
            return parent[x];
        }

        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX != rootY) {
                if (rank[rootX] < rank[rootY]) {
                    parent[rootX] = rootY;
                } else if (rank[rootX] > rank[rootY]) {
                    parent[rootY] = rootX;
                } else {
                    parent[rootY] = rootX;
                    rank[rootX]++;
                }
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        int m = requests.length;
        boolean[] result = new boolean[m];

        for (int i = 0; i < m; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = dsu.find(u);
            int rootV = dsu.find(v);

            // Already in the same friend group
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canBeFriends = true;
            for (int[] res : restrictions) {
                int rootX = dsu.find(res[0]);
                int rootY = dsu.find(res[1]);

                // Check if merging rootU and rootV connects restricted pair (x, y)
                if ((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)) {
                    canBeFriends = false;
                    break;
                }
            }

            if (canBeFriends) {
                dsu.union(rootU, rootV);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}
