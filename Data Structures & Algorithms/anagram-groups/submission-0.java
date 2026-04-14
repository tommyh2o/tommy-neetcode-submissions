class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        for (String s : strs) {
            boolean found = false;
            for (int i=0; i < result.size(); i++) {
                String curr = result.get(i).get(0);
                if(isAnagram(s, curr)) {
                    found = true;
                    result.get(i).add(s);
                }
            }
            if (!found) {
                List<String> toAdd = new ArrayList<>();
                toAdd.add(s);
                result.add(toAdd);
            }
        }
        return result;
    }

    private boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int [] alpha = new int [26];
        for(int i = 0; i < s.length(); i++) {
            alpha[s.charAt(i) - 'a']++;
            alpha[t.charAt(i) - 'a']--;
        }
        for(int j = 0; j < alpha.length; j++) {
            if (alpha[j] != 0) {
                return false;
            }
        }
        return true;
    }
}
