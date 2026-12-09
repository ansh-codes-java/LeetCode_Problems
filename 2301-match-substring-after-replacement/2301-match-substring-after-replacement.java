class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n = sub.length();

        HashMap<Character,HashSet<Character>> map = new HashMap<>();
        for(int i=0; i<mappings.length; i++){
            map.putIfAbsent(mappings[i][0],new HashSet<>());
            map.get(mappings[i][0]).add(mappings[i][1]);
        }
        for(int i=0; i<=m-n; i++){
            boolean flag = true;

            for(int j=0; j<n; j++){
                char ch1 = s.charAt(i+j);
                char ch2 = sub.charAt(j);
                
                if(ch1!=ch2 && (!map.containsKey(ch2) || !map.get(ch2).contains(ch1))){
                    flag = false;
                    break;
                }
            }
            if(flag) return true;
        }
        return false;
    }
}