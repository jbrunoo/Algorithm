import java.util.*;

class Solution {
    public int solution(int[] nums) {
        Set<Integer> a = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            a.add(nums[i]);
        }
        int r = nums.length / 2;
        
        return Math.min(r, a.size());
    }
    
}