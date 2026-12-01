class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> mySet = new HashSet<>();
        for(int i : nums) {
            boolean duplicate = mySet.add(i);
            if(!duplicate) {
                return true;
            }
        }
        return false;
    }
}