class Solution {
    public String largestGoodInteger(String num) {
        int i = 0;
        int ans = -1;
        while(i<num.length()){
            int j = i;
            char ch = num.charAt(i);
            while(j<num.length() && ch == num.charAt(j)) j++;

            if(j-i >= 3){ 
                int digit = ch-'0';
                ans = Math.max(ans,digit);
            }
            i = j;
        }
        
        if(ans != -1){
            char digit = (char)(ans+'0');
            num = ""+digit+digit+digit;
            return num;
        }
        
        return "";
    }
}