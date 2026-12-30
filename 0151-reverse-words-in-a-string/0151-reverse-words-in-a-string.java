class Solution {
    public String reverseWords(String s) {
        int n = s.length();
        int i = n-1;
        int j = i; 

        StringBuilder ans = new StringBuilder();
        while(i>=0){
            while(i>=0 && s.charAt(i) == ' ') i--;
            j = i;
            while(j>=0 && s.charAt(j) != ' ') j--;
            ans.append(s.substring(j+1,i+1));

            while(j>=0 && s.charAt(j) == ' ') j--;
            if(j>=0 && s.charAt(j) != ' ') ans.append(" ");
            i=j;
        }
        return ans.toString();
    }
    // public String reverseWords(String s) {
    //    String[] st = s.trim().split("\\s+");
    //    StringBuilder sb = new StringBuilder();
    //    for(int i = st.length-1; i>=0; i--){
    //         sb.append(st[i]);
    //         if(i>0) sb.append(" ");
    //    }
    //    return sb.toString();
    // }
}