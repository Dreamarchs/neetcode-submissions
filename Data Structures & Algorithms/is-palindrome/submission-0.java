class Solution {
    public boolean isPalindrome(String s) {
        String newString = s.trim().toLowerCase();
        int p1 = 0;
        int p2 = newString.length() - 1;
        boolean result = false;
        while (p1 < p2) {
            if(!Character.isLetterOrDigit(newString.charAt(p1))) {
                p1++;
                continue;
            }
            if(!Character.isLetterOrDigit(newString.charAt(p2))) {
                p2--;
                continue;
            }
            if(Character.toLowerCase(newString.charAt(p1)) != Character.toLowerCase(newString.charAt(p2))){
                break;
            }
            p1++;
            p2--;
        }
        if (p1 >= p2) {
            result = true;
        }
        return result;
    }
}
