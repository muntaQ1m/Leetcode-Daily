class Solution {
    public String resultingString(String s) {
        Stack <Character> stack = new Stack<>();

        for (char ch: s.toCharArray()) {
            if (!stack.isEmpty() && (stack.peek() =='z' && ch =='a'))
                stack.pop();
            
            else if (!stack.isEmpty() && stack.peek() =='a' && ch =='z')
                stack.pop();
            
            else if (!stack.isEmpty() && Math.abs (stack.peek()-ch) == 1)
                stack.pop();
            else
                stack.push (ch);
        }
        if (stack.isEmpty())
            return ""; 
        StringBuilder sb = new StringBuilder();
        for (char ch: stack)
            sb.append (ch);
        return sb.toString();
    }
}