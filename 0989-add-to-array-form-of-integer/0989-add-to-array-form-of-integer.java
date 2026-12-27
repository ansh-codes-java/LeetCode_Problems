class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        int n = num.length;
        int sum = 0;
        int carry = 0;
        int digit = 0;
        int i=n-1;
        while(i>=0 || k!=0 || carry!=0){
            digit=k%10;
            k=k/10;
            if(i>=0) sum=num[i]+digit+carry;
            else sum=digit+carry;
            i--;
            list.add(sum%10);
            carry=sum/10;
        }
        
        Collections.reverse(list);
        return list;
    }
}