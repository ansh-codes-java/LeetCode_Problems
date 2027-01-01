class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] freq = new int[26];
        for(char ch : chars.toCharArray()) freq[ch-'a']++;
        int ans = 0;
        for(String str : words){
            int[] strfreq = new int[26];
            int i = 0;
            for(i = 0; i<str.length(); i++){
                char ch = str.charAt(i);
                strfreq[ch-'a']++;
                if(freq[ch-'a'] < strfreq[ch-'a']) break;
            }
            if(i == str.length()) ans+=str.length();
        }
        return ans;
    }
}