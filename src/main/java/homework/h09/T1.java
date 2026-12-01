package homework.h09;
import java.util.HashMap;
import java.util.Map;

// base
// https://leetcode.com/problems/number-of-good-pairs/
public class T1 {
    public int numIdenticalPairs(int[] nums) {
        Map<Integer, Integer> countMap = new HashMap<>();
        int goodPairs = 0;

        for (int num : nums) {
            int currentCount = countMap.getOrDefault(num, 0);

            goodPairs += currentCount;

            countMap.put(num, currentCount + 1);
        }

        return goodPairs;
    }
}