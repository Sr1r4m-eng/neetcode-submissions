class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> anagram_s = new HashMap<>();
        HashMap<Character, Integer> anagram_t = new HashMap<>();
        if(s.length()!=t.length()){
            return false;
        }
        else{
            for(int i = 0; i<s.length(); i++){
                char c = s.charAt(i);
                anagram_s.put(c, anagram_s.getOrDefault(c, 0) + 1);
            }
            for(int j = 0; j<t.length(); j++){
                char d = t.charAt(j);
                anagram_t.put(d, anagram_t.getOrDefault(d, 0) + 1);
            }
        }
        if(!anagram_s.equals(anagram_t)){
            return false;
        }
        else{
            return true;
        }
    }
}