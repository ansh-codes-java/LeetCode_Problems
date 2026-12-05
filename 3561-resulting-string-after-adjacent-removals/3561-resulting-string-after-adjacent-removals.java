class Solution {
    public String resultingString(String s) {
        char[] ele = new char[s.length()];
        int top = -1;
        for(char ch : s.toCharArray()){
            if(top>=0 && (Math.abs(ch-ele[top])==1 || Math.abs(ch-ele[top])==25)){
                top--;
            }
            else{
                ele[++top]=ch;
            }
        }
        return new String(ele,0,top+1);
    }
    // Using Only StringBuilder
    //public String resultingString(String s) {
    //     StringBuilder sb = new StringBuilder();
    //     for(int i=0; i<s.length(); i++){
    //         char ch = s.charAt(i);
    //         int n = sb.length();
    //         if(n>0){
    //             if(Math.abs(ch-sb.charAt(n-1))==1 || Math.abs(ch-sb.charAt(n-1))==25){
    //                 sb.deleteCharAt(n-1);
    //                 continue;
    //             }
    //         }
    //         sb.append(ch);
    //     }
    //     return sb.toString();
    // }
    /*
    //Using Stack + String Builder
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        st.push(s.charAt(0));
        for(int i = 1; i<s.length(); i++){
            char ele = s.charAt(i);
            if(st.isEmpty()) st.push(ele);
            else if(Math.abs(ele-st.peek())==1 || Math.abs(ele-st.peek())==25) st.pop();
            else st.push(ele);
        }
        StringBuilder sb = new StringBuilder();
        while(st.size()!=0) sb.append(st.pop());
        return sb.reverse().toString();
    }*/
}