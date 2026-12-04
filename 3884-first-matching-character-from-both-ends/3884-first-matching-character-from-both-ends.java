class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for(int i=0;i<=s.length()/2;i++){
            if(s.charAt(i)==s.charAt(n-i-1)) return i ;
        }
        return -1;
    }
    // TWO POINTER METHOD
    // public int firstMatchingIndex(String s) {
    //     int i = 0;
    //     int j = s.length()-1;
    //     while(i<=j){
    //         if(s.charAt(i)==s.charAt(j)) return i;
    //         i++;
    //         j--;
    //     }
    //     return -1;
    // }
}