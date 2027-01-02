class Solution {
    public String largestGoodInteger(String num) {
        int i = 1;
        char maxChar = ' ';
        while(i < num.length()-1){
            char prev = num.charAt(i-1);
            char curr = num.charAt(i);
            char next = num.charAt(i+1);
            if(prev  == curr && curr == next){
                if(maxChar < curr){
                    maxChar = curr;
                }
            }
            i++;
        }
        if(maxChar != ' ') return new String(new char[]{maxChar,maxChar,maxChar});
        return "";
    }
    /*public String largestGoodInteger(String num) {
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
    }*/
}