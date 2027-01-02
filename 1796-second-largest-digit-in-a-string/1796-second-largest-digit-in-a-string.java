class Solution {
    public int secondHighest(String s) {
        
        int highest = -1;
        int secondHighest = -1;

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int digit = ch-'0';
                if(digit > highest){
                    secondHighest = highest;
                    highest = digit;
                }
                else if(highest > digit && secondHighest < digit){
                    secondHighest = digit;
                }
            }
        }
        return secondHighest;
    }
    /* Brute Force
    // public int secondHighest(String s) {
    //     s = s.replaceAll("\\D","");
    //     int[] freq = new int[10];
    //     for(char ch : s.toCharArray()){
    //         freq[ch-'0']++;
    //     }
    //     int k = 0;
    //     for(int i=9; i>=0; i--){
    //         if(freq[i]>0){
    //             k++;
    //             if(k==2) return i;
    //         }
    //     }
    //     return -1;
    // }*/
}