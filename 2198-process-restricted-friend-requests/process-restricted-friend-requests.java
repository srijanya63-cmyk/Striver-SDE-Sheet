
class Solution {

    int[] parent;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            boolean valid = true;

            // Check all restrictions
            for (int[] r : restrictions) {

                int a = find(r[0]);
                int b = find(r[1]);

                if ((pu == a && pv == b) ||
                    (pu == b && pv == a)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[pu] = pv;
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}
