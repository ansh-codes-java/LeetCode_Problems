class Solution {
    public void shift(char[] arr, int i, int j){
        int ele = arr[j]-'0';
        arr[j]=(char)(arr[i]+ele);
    }
    public String replaceDigits(String s) {
        char[] chr = s.toCharArray();
        for(int i=1; i<chr.length; i+=2){
            shift(chr,i-1,i);
        }
        return new String(chr);
    }
}