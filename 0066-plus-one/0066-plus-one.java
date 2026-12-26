class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;

        int i=0;
        for(i=n-1; i>=0; i--){
            if(digits[i]<9){
                digits[i]=digits[i]+1;
                return digits;
            }
            else digits[i]=0;
        }

        int[] newarr = new int[n+1];
        newarr[0]=1;
        for(int j=0; j<n; j++){
            newarr[j+1]=digits[j];
        }
        
        return newarr;
    }
    /*
     public int[] plusOne(int[] digits) {
        int n = digits.length;
        int carry=0;
        for(int i=n-1; i>=0; i--){
            if(digits[i]<9 && carry==0){
                digits[i]=digits[i]+1;
                break;
            }
            else if(digits[i]==9){ 
                digits[i]=0;
                carry=1;
            }
            else{
                if(digits[i]<9){
                    digits[i]=digits[i]+1;
                    carry=0;
                    break;
                }
            }
        }
        if(carry==1){
            int[] ans = new int[n+1];
            ans[0]=1;
            for(int i=0; i<n; i++){
                ans[i+1]=digits[i];
            }
            return ans;
        }
        return digits;
    }*/
}