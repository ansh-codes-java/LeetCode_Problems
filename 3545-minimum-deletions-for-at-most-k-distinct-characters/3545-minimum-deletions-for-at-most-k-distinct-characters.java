class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int cnt=0;
        for(char ch : s.toCharArray()){
            int ele = ch-'a';
            if(freq[ele]==0) cnt++;
            freq[ele]++;
        }

        if(cnt==k) return 0;

        int del = 0;
        while(cnt>k){
            int val=Integer.MAX_VALUE;
            int pos = 0;
            for(int i=0; i<freq.length; i++){
                if(freq[i]!=0 && val>freq[i]){
                    val=freq[i];
                    pos=i;
                }
            }
            del+=val;
            freq[pos]=0;
            cnt--;
        }
        return del;
    }
    /*//  SELF WRITTEN CODE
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
    }*/
}