class Solution {
    public int[] nextShortLeft(int[] nums){
        int n = nums.length;
        int[] nsl = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i=0; i<n; i++){
            while(!st.isEmpty() && nums[i]<=nums[st.peek()]) st.pop();
            if(st.isEmpty()){
                nsl[i]=-1;
            }
            else nsl[i]=st.peek();
            st.push(i);
        }

        return nsl;
    }
    public int[] nextShortRight(int[] nums){
       int n = nums.length;
        int[] nsr = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i=n-1; i>=0; i--){
            while(!st.isEmpty() && nums[i]<nums[st.peek()]) st.pop();
            if(st.isEmpty()){
                nsr[i]=n;
            }
            else nsr[i]=st.peek();
            st.push(i);
        }

        return nsr;
    }
    public long sumSubarrayMins(int[] arr) {
        int n = arr.length;

        int[] nsl = nextShortLeft(arr);
        int[] nsr = nextShortRight(arr);

        long ans = 0;
        

        for(int i=0; i<n; i++){
            int left=i-nsl[i];
            int right=nsr[i]-i;

            ans=(ans+(long)left*right*arr[i]);
        }
        return ans;
    }
    public int[] nextGreatestLeft(int[] nums){
        int n = nums.length;
        int[] ngl = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i=0; i<n; i++){
            while(!st.isEmpty() && nums[i]>=nums[st.peek()]) st.pop();
            if(st.isEmpty()){
                ngl[i]=-1;
            }
            else ngl[i]=st.peek();
            st.push(i);
        }

        return ngl;
    }
    public int[] nextGreatestRight(int[] nums){
       int n = nums.length;
        int[] ngr = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i=n-1; i>=0; i--){
            while(!st.isEmpty() && nums[i]>nums[st.peek()]) st.pop();
            if(st.isEmpty()){
                ngr[i]=n;
            }
            else ngr[i]=st.peek();
            st.push(i);
        }

        return ngr;
    }
    public long sumSubarrayMax(int[] arr) {
        int n = arr.length;

        int[] ngl = nextGreatestLeft(arr);
        int[] ngr = nextGreatestRight(arr);

        long ans = 0;
        

        for(int i=0; i<n; i++){
            int left=i-ngl[i];
            int right=ngr[i]-i;

            ans=(ans+(long)left*right*arr[i]);
        }
        return ans;
    }
    public long subArrayRanges(int[] nums) {
        return sumSubarrayMax(nums)-sumSubarrayMins(nums);
    }
}
/*// Brute Force
 public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long sum=0;
        
        for(int i=0; i<n; i++){
            int max=nums[i];
            int min=nums[i];
            for(int j=i; j<n; j++){
                max=Math.max(max,nums[j]);
                min=Math.min(min,nums[j]);
                sum+=(max-min);
            }
        }
        return sum;
    }*/