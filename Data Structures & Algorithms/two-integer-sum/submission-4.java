class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        int a =0;
        int b =0;
        for (int i = 0; i < nums.length; i++) {
            if(map.containsKey(target - nums[i])) {
                a = map.get(target - nums[i]);
                b = i;
            } else {
                map.put(nums[i], i);
            }
        }
        return new int[]{a,b};
    }
}
