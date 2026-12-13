// class Solution {
//     public String replaceDigits(String s) {
//         StringBuilder sb = new StringBuilder();
//         for (int i = 0; i < s.length(); i++) {
//             if (i % 2 != 0) {
//                 char letter = s.charAt(i - 1);
//                 int shift = s.charAt(i) - '0'; 
//                 sb.append((char) (letter + shift)); 
//             } else {
//                 sb.append(s.charAt(i));
//             }
//         }
//         return sb.toString();
//     }
// }


class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        
        // Step by 2, only looking at the odd indices (the digits)
        for (int i = 1; i < arr.length; i += 2) {
            // arr[i-1] is the letter, arr[i] is the digit
            // arr[i] - '0' converts the char digit to an int
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        }
        
        return new String(arr);
    }
}