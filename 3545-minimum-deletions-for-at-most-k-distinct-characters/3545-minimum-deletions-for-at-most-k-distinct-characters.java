class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray()){
            int ele = ch-'a';
            freq[ele]++;
        }
        int cnt=0;
        for(int i=0; i<freq.length; i++){
            if(freq[i]==0) freq[i]=16;
            else cnt++;
        }
        Arrays.sort(freq);
        int j=0;
        int del=0;
        while(cnt>k){
            del+=freq[j++];
            cnt--;
        }
        return del;
    }
}