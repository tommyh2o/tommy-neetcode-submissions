class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> mapping = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            if(mapping.containsKey(nums[i])) {
                mapping.put(nums[i], mapping.get(nums[i]) + 1);
            } else {
                mapping.put(nums[i], 1);
            }
        }
        int [] result = new int[k];
        for (int j = 0; j < k; j++) {
            int toAdd = -1;
            int currMax = 0;
            for (int key : mapping.keySet()) {
                if (mapping.get(key) > currMax) {
                    currMax = mapping.get(key);
                    toAdd = key;
                }
            }
            result[j] = toAdd;
            mapping.remove(toAdd);
        }
        return result;
    }
}
