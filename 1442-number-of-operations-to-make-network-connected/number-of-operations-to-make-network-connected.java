import java.util.Arrays;

class Solution {

    static int findParent(int node, int[] par) {
        if (par[node] == node) return node;
        return par[node] = findParent(par[node], par);
    }

    static void union(int u, int v, int[] parent, int[] rank) {
        int pu = findParent(u, parent);
        int pv = findParent(v, parent);
        if (pu == pv) return;

        if (rank[pu] < rank[pv]) {
            parent[pu] = pv;
        } else if (rank[pv] < rank[pu]) {
            parent[pv] = pu;
        } else {
            parent[pv] = pu;
            rank[pu]++;
        }
    }

    public int makeConnected(int n, int[][] connections) {
        int[] par = new int[n];
        int[] rank = new int[n];
        Arrays.fill(rank, 0);

        for (int i = 0; i < n; i++) {
            par[i] = i;
        }

        int ext = 0;
        for (int[] edge : connections) {
            int pu = findParent(edge[0], par);
            int pv = findParent(edge[1], par);

            if (pu == pv) {
                ext++;
            } else {
                union(edge[0], edge[1], par, rank);
            }
        }

        int com = 0;
        for (int i = 0; i < n; i++) {
            if (findParent(i, par) == i) {
                com++;
            }
        }

        if (ext >= com - 1) return com - 1;
        return -1;
    }
}