class Solution {
    public int[] twoSum(int[] numbers, int target) {
        for (int i=0; i < numbers.length-1; i++) {
            int j = Arrays.binarySearch(numbers, i+1, numbers.length, target - numbers[i]);
            if(j > -1 && j > i) {
                return new int[] {i+1, j+1};
            }
        }
        return new int[2];
    }
}
