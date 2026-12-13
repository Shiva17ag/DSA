class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> stack1 = new Stack<>();
        for(char c : s.toCharArray()){
            if(c!='#'){
                stack1.push(c);
            }else if(!stack1.isEmpty()){
                stack1.pop();
            }
        }
        Stack<Character> stack2 = new Stack<>();
        for(char c : t.toCharArray()){
            if(c!='#'){
                stack2.push(c);
            }else if(!stack2.isEmpty()){
                stack2.pop();
            }
        }
        boolean isEqual = stack1.equals(stack2);
        return isEqual;
    }
}