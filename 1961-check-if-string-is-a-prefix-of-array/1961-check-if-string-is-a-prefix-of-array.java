class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String n = new String("");
        for (int i=0;i<words.length;i++){
            n += words[i];
            if (s.equals(n)){
                return true;
            }
                

        }return false;
    }
}