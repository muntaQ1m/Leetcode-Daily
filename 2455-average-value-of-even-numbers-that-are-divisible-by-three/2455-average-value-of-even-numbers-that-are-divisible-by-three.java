class Solution {
    public int averageValue(int[] nums) {
        int counter=0, sum=0;
        for (int i=0; i<nums.length; i++) {
            if (nums[i] %2 ==0 && nums[i]%3 ==0) {
                sum += nums[i];
                counter++;
            }
        }
        if (counter !=0)
            return sum / counter;
        return 0;
    }
}