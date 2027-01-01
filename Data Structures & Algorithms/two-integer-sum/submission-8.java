class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];
        int value;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int j = 0; j < nums.length; j++) {
            value = target - nums[j];
            if (map.containsKey(value) && map.get(value) != j) {
                result[0] = j;
                result[1] = map.get(value);
                return result;
            }
        }
        return result;
    }
}
