class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0; // Largest absolute value
        long max2 = 0; // Second largest absolute value
        
        for (int x : nums) {
            long absX = Math.abs((long) x);
            
            if (absX >= max1) {
                max2 = max1;
                max1 = absX;
            } else if (absX > max2) {
                max2 = absX;
            }
        }
        
        // Multiply by 100000L to ensure 64-bit long arithmetic and prevent overflow
        return max1 * max2 * 100000L;
    }
}