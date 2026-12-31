class Solution {
    public boolean isPermutedString(int[] count1, int[] count2){
        
        for(int i=0; i<26; i++){
            if(count1[i] != count2[i]) return false;
        }
        return true;
    }
    public boolean checkInclusion(String pat, String txt) {
        if(txt.length() < pat.length()) return false;
        
        int m = pat.length();
        int[] count1 = new int[26];
        // Count the frequency of element present in pattern.
        for(int i=0; i<m; i++){
            char ch = pat.charAt(i);
            count1[ch-'a']++;
        }
        
        // Count the frequency of starting equal element to the 
        // size of pattern to chech the no. of elements are same 
        // or not.
        int windowLen = m;
        int[] count2 = new int[26];
        for(int i=0; i<windowLen; i++){
            char ch = txt.charAt(i);
            count2[ch-'a']++;
        }
        
        if(isPermutedString(count1,count2)) return true;
        
        int j = windowLen;
        while(j<txt.length()){
            int outgoing = j-windowLen;
            count2[txt.charAt(outgoing)-'a']--;
            
            int incoming = j;
            count2[txt.charAt(incoming)-'a']++;
            
            if(isPermutedString(count1,count2)) return true;
            j++;
        }
        return false;
    }
    /*  USING HASHMAP
     public boolean containsPermutation(HashMap<Character,Integer> map1,
                                       HashMap<Character,Integer> map2) {
        if(map1.size() != map2.size()) return false;

        for(char ele : map1.keySet()) {
            if(!map2.containsKey(ele) ||
               !map1.get(ele).equals(map2.get(ele))) {
                return false;
            }
        }
        return true;
    }

    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;

        HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();

        for(int i = 0; i < s1.length(); i++) {
            char ele = s1.charAt(i);
            map1.put(ele, map1.getOrDefault(ele, 0) + 1);
        }

        int window = s1.length();

        for(int i = 0; i < window; i++) {
            char ele = s2.charAt(i);
            map2.put(ele, map2.getOrDefault(ele, 0) + 1);
        }

        if(containsPermutation(map1, map2)) return true;

        int j = window;

        while(j < s2.length()) {

            // Remove outgoing character
            char outgoing = s2.charAt(j - window);

            if(map2.get(outgoing) > 1) {
                map2.put(outgoing, map2.get(outgoing) - 1);
            } else {
                map2.remove(outgoing);
            }

            // Add incoming character
            char incoming = s2.charAt(j);
            map2.put(incoming, map2.getOrDefault(incoming, 0) + 1);

            if(containsPermutation(map1, map2)) return true;

            j++;
        }

        return false;
    }*/
}