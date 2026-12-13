class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i % 2 != 0) {
                char letter = s.charAt(i - 1);
                int shift = s.charAt(i) - '0'; // FIX: Get the digit at the current odd index
                
                // FIX: Add the shift directly to the letter, then cast back to char
                sb.append((char) (letter + shift)); 
            } else {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}