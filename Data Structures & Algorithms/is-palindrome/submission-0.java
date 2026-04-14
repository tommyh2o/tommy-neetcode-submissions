class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        int index_one = 0;
        int index_two = s.length() - 1;
        while(index_one < s.length()) {
            if(!Character.isLetterOrDigit(s.charAt(index_one))) {
                index_one++;
            } else if (!Character.isLetterOrDigit(s.charAt(index_two))) {
                index_two--;
            } else {
                if(s.charAt(index_one) != s.charAt(index_two)) {
                    return false;
                } else {
                    index_one++;
                    index_two--;
                }
            }
        }
        return true;
    }
}
