class Solution {
    public int countPrefixes(String[] words, String s) {
        int counter=0;
        for (String str: words) {
            if (s.startsWith (str))
                counter++;
        }
        return counter;
    }
}