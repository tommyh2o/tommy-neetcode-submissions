class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Example Test Case:
        // nums:[2, 5, 5, 8], target: 10
        // Two values add up to 10: 2 & 8 and 5 & 5
        // Would select 5 & 5 since they show up first?
        int [] result = new int[2];
        // Key: A value in the array
        // Value: The index of that value in the array
        Map<Integer, Integer> passed = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            int find = target - nums[i];
            if (passed.containsKey(find)) {
                result[0] = passed.get(find);
                result[1] = i;
                return result;
            } else {
                passed.put(nums[i], i);
            }
        }
        return result;
    }
}
