class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0) return 0;
        if(nums.length == 1) return 1;
        Arrays.sort(nums);
        List<Integer> counts = new ArrayList<>();

        int count = 1;
        for(int i = 0; i < nums.length-1; i++) {
            if(nums[i+1] - nums[i] == 1) count += 1;
            else if(nums[i+1] - nums[i] == 0) continue;
            else {
                counts.add(count);
                count = 1;
            }
        }
        counts.add(count);
        Collections.sort(counts, Collections.reverseOrder());
        return counts.get(0);
    }
}
