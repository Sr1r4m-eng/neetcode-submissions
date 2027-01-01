class Solution {
    public boolean isPalindrome(String s) {
        String t = s.toLowerCase();
        t = t.replaceAll("[^a-zA-Z0-9]", "");
        int j = t.length()-1;
        for(int i = 0; i<j; i++){
            if(t.charAt(i) != t.charAt(j)){
                return false;
            }
            j--;
        }
        return true;
    }
}