
class Solution {
public:
    bool matchReplacement(string s, string sub, vector<vector<char>>& mappings) {
        vector<vector<bool>> can(128, vector<bool>(128, false));

        for (auto &m : mappings) {
            can[m[0]][m[1]] = true;
        }

        for (int i = 0; i + sub.size() <= s.size(); i++) {
            bool match = true;

            for (int j = 0; j < sub.size(); j++) {
                if (s[i + j] != sub[j] &&
                    !can[sub[j]][s[i + j]]) {
                    match = false;
                    break;
                }
            }

            if (match) return true;
        }

        return false;
    }
};
