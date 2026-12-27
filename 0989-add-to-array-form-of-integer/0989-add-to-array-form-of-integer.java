class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        int n = num.length;
        for(int i=n-1; i>=0; i--){
            int sum = num[i]+k;
            num[i]=sum%10;
            k=sum/10;

            if(k==0) break;
        }
        for(int ele : num) list.add(ele);

        while(k!=0){
            list.add(0,k%10);
            k=k/10;
        }
        return list;
    }
    /*
    public List<Integer> addToArrayForm(int[] num, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        int n = num.length;
        int sum = 0;
        int carry = 0;
        int digit = 0;
        int i=n-1;

        while(i>=0 || k!=0 || carry!=0){
            // Take the last value of k for adding to the num array and carry.
            digit=k%10;
            k=k/10;
            // Adding value if num[i] is not completely traversed otherwise we are only add digit and carry .
            if(i!=-1){
                sum=num[i]+digit+carry;
                i--;
            }    
            else sum=digit+carry;
            // Adding element to the list.
            list.add(sum%10);
            carry=sum/10;
        }
        
        Collections.reverse(list);
        return list;
    }
    */
}