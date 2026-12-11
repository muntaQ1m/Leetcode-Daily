class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        
        for (String str : words) {
            sb.append(str);
            
            // If we exactly matched s, we found our k!
            if (sb.toString().equals(s)) {
                return true;
            }
            
            // If the built string is already longer than s, 
            // it's impossible to match exactly, so stop early.
            if (sb.length() > s.length()) {
                return false; 
            }
        }
        
        return false;
    }
}