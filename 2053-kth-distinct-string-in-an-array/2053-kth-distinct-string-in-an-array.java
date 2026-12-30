import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freqMap = new HashMap<>();
        
        // Step 1: Count occurrences of each string
        for (String str : arr) {
            freqMap.put(str, freqMap.getOrDefault(str, 0) + 1);
        }
        
        // Step 2: Traverse in original order to find the kth distinct string
        for (String str : arr) {
            if (freqMap.get(str) == 1) {
                k--;
                if (k == 0) {
                    return str;
                }
            }
        }
        
        // Fewer than k distinct strings exist
        return "";
    }
}
