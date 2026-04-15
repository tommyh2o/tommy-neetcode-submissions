class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] result = new int[nums.length];
        for(int i = 0; i < nums.length; i++) {
            int curr = 1;
            for(int j = 0; j < nums.length; j++) {
                if (i != j) {
                    curr *= nums[j];
                }
            }
            result[i] = curr;
        }
        return result;
    }
}  
