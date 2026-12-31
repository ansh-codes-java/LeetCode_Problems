class Solution {
    public char findTheDifference(String s, String t) {
        int XOR = 0;
        for(char ch : s.toCharArray()) XOR^=ch;
        for(char ch : t.toCharArray()) XOR^=ch;

        return (char)XOR;
    }
    /*public char findTheDifference(String s, String t) {
        int sum_s = 0;
        
        for(char ch : s.toCharArray()) sum_s+=ch;

        int sum_t = 0;
        
        for(char ch : t.toCharArray()) sum_t+=ch;

        return (char)(sum_t-sum_s);
    }
    */
    /*public char findTheDifference(String s, String t) {
        int[] freq = new int[26];
        char ans = 'a';
        for(char ch : s.toCharArray()) freq[ch-'a']++;
        for(char ch : t.toCharArray()){
            freq[ch-'a']--;
            if(freq[ch-'a']<0) ans = ch;
        }
        return ans;
    }*/
}