// class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//         StringBuilder sb = new StringBuilder();
        
//         for (String str : words) {
//             sb.append(str);
            
//             // If we exactly matched s, we found our k!
//             if (sb.toString().equals(s)) {
//                 return true;
//             }
            
//             // If the built string is already longer than s, 
//             // it's impossible to match exactly, so stop early.
//             if (sb.length() > s.length()) {
//                 return false; 
//             }
//         }
        
//         return false;
//     }
// }

// While the fixed StringBuilder approach works, calling sb.toString() and comparing strings inside the loop creates unnecessary overhead. 
// The most efficient way to solve this is to use a Two-Pointer / Index matching approach. This avoids creating any new strings and runs in O(N) time with O(1) extra space.
// Why the optimal approach is better:

//     No Extra Memory: It doesn't allocate memory for a StringBuilder or new Strings.
//     Faster: It stops checking characters the millisecond it finds a mismatch, rather than building whole words in memory first.

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int sIndex = 0; // Tracks our position in string 's'
        
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                // If we run out of characters in 's' OR the characters don't match
                if (sIndex >= s.length() || s.charAt(sIndex) != word.charAt(i)) {
                    return false;
                }
                sIndex++;
            }
            
            // If we finished checking the current word and exactly reached the end of 's'
            if (sIndex == s.length()) {
                return true;
            }
        }
        
        return false;
    }
}