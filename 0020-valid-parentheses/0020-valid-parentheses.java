class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        boolean isValid = true;
        for(char c : s.toCharArray()){
            if(c=='('||c=='{'||c=='['){
                stack.push(c);
            }else{
                if(stack.isEmpty()){
                    isValid = false;
                    break;
                }
                char top = stack.pop();
                if((c==')'&&top!='(')||(c=='}'&&top!='{')||(c==']'&&top!='[')){
                    isValid = false;
                    break;
                }
            }
        }
        if(!stack.isEmpty()){
            isValid = false;
        }
        return isValid;
    }
}