class Solution {
    public int secondHighest(String s) {
        s = s.replaceAll("\\D","");
        int[] freq = new int[10];
        for(char ch : s.toCharArray()){
            freq[ch-'0']++;
        }
        int k = 0;
        for(int i=9; i>=0; i--){
            if(freq[i]>0){
                k++;
                if(k==2) return i;
            }
        }
        return -1;
    }
}