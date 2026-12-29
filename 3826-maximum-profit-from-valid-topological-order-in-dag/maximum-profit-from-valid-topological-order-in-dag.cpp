
class Solution {
public:
    long long maxProfit(int n, vector<vector<int>>& edges,
                        vector<int>& score) {

        vector<int> pre(n, 0);

        // Build prerequisite masks
        for (auto &e : edges) {
            int u = e[0];
            int v = e[1];

            pre[v] |= (1 << u);
        }

        int total = 1 << n;

        vector<long long> dp(total, LLONG_MIN);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == LLONG_MIN)
                continue;

            int pos = __builtin_popcount((unsigned)mask) + 1;

            // Try every unprocessed node
            for (int i = 0; i < n; i++) {

                // Already processed
                if (mask & (1 << i))
                    continue;

                // Prerequisites not completed
                if ((mask & pre[i]) != pre[i])
                    continue;

                int newMask = mask | (1 << i);

                long long profit = 1LL * score[i] * pos;

                dp[newMask] = max(
                    dp[newMask],
                    dp[mask] + profit
                );
            }
        }

        return dp[total - 1];
    }
};
