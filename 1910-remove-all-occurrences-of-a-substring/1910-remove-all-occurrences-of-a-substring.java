class Solution {
    public String removeOccurrences(String s, String part) {
        while(s.contains(part)){
            int index = s.indexOf(part);

            s = s.substring(0,index)+s.substring(index+part.length());
        }
        return s;
    }
    /* // Using Build in methods
    public String removeOccurrences(String s, String part) {
        String ans = s;
        while(ans.contains(part)){
            ans=ans.replaceFirst(part,"");
        }
        return ans;
    }
    */
}