class Solution {
    public int findComplement(int num) {
        String s = Integer.toBinaryString(num);

        char[] ara = s.toCharArray();

        for (int i = 0; i < ara.length; i++) {
            if (ara[i] == '1')
                ara[i] = '0';
            else
                ara[i] = '1';
        }

        String complement = new String(ara);

        return Integer.parseInt(complement, 2);        
    }
}