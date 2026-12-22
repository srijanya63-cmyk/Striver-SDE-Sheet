
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Step 1: Count frequency
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            freq[ch - 'a']++;
        }

        // Step 2: Store non-zero frequencies
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                list.add(freq[i]);
            }
        }

        // Step 3: If distinct <= k
        if (list.size() <= k) {
            return 0;
        }

        // Step 4: Sort frequencies
        Collections.sort(list);

        // Step 5: Delete smallest frequencies
        int deletions = 0;

        int remove = list.size() - k;

        for (int i = 0; i < remove; i++) {
            deletions += list.get(i);
        }

        return deletions;
    }
}
