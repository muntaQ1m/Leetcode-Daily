class Solution {
    public int prefixCount(String[] words, String pref) {
        int counter=0;
        for (String s : words) {
            if (s.startsWith (pref))
                counter++;
        }
        return counter;
    }
}