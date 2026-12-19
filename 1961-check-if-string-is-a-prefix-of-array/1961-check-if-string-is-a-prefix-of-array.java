class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder temp = new StringBuilder();
        int n = s.length();
        for(String word : words){
            temp.append(word);
            if(temp.length()>n) return false;
            
            if(temp.toString().equals(s)) return true;
        }
        return false;
    }
}