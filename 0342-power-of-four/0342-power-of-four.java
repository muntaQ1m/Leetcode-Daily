class Solution {
    public boolean isPowerOfFour(int n) {
        if (n<=0)
            return false;
        int count=0;
        while ((n&1) == 0) {
            count++;
            n = n >> 1;
        }
        return count%2 ==0 && n==1;
    }
}