class Solution {
    public String removeOccurrences(String s, String part) {
        String ans = s;
        while(ans.contains(part)){
            ans=ans.replaceFirst(part,"");
        }
        return ans;
    }
}