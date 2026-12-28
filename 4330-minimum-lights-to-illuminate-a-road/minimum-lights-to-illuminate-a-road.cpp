class Solution {
public:
    int minLights(vector<int>& lights) {
        int n = lights.size();

        vector<int> diff(n + 2, 0);

        // Existing bulbs coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = max(0, i - lights[i]);
                int r = min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int active = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active == 0) {
                ans++;

                // Place additional bulb
                int bulb = min(i + 1, n - 1);
                int r = min(n - 1, bulb + 1);

                // Coverage starts at current position i
                active++;

                // Remove its coverage after r
                diff[r + 1]--;
            }
        }

        return ans;
    }
};