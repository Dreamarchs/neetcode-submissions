class Solution {
    public boolean isValid(String s) {
        int counter = 0;
        int stringLength = s.length();
        ArrayList<String> stack = new ArrayList<>();
        while (counter < stringLength) {
            char currentChar = s.charAt(counter);
            if(counter == 0 || stack.isEmpty()){
                stack.add(String.valueOf(currentChar));
                counter++;
            }
             else if (currentChar == '}' && stack.get(stack.size() - 1).equals("{") ) {
                stack.remove(stack.size() - 1);
                counter++;
            } else if (currentChar == ']' && stack.get(stack.size() - 1).equals("[")) {
                stack.remove(stack.size() - 1);
                counter++;
            } else if (currentChar == ')' && stack.get(stack.size() - 1).equals("(")) {
                stack.remove(stack.size() - 1);
                counter++;
            } else {
                stack.add(String.valueOf(currentChar));
                counter++;
            }
        }
        return stack.size() == 0;
    }
}
