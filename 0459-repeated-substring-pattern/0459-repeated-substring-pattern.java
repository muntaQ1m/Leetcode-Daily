class Solution {
    // public boolean repeatedSubstringPattern(String s) {
    //     int n = s.length();

    //     for (int i=1; i<=n/2; i++) {
    //         String substring = s.substring (0,i);
    //         StringBuilder repeated = new StringBuilder ();
            
    //         for (int j=0; j<n/i; j++) {
    //             repeated.append (substring);
    //         }
    //         if (repeated.toString().equals (s))
    //             return true;
    //     }
    //     return false;
    // }


//If a string consists of a repeating substring, then it will appear inside the original string concatenated with itself, after removing the first and last characters.
    public boolean repeatedSubstringPattern(String s) {
        String doubled = s+s;

        return doubled.substring (1,doubled.length()-1).contains (s);
    }
    
}