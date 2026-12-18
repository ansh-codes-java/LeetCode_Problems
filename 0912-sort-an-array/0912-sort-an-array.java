class Solution {
     public void merge(int[] arr, int l, int mid, int r){
        int h = 0; int i = l; int j = mid+1;
        int[] sub = new int[r-l+1];
        
        while((i<=mid) && (j<=r)){
            if(arr[i]<arr[j]) sub[h++]=arr[i++];
            else sub[h++]=arr[j++];
        }
        while(i<=mid) sub[h++]=arr[i++];
        while(j<=r) sub[h++]=arr[j++];
        
        for(int k = 0; k<sub.length; k++) arr[l+k]=sub[k];
    }
     public void mergeSort(int arr[], int l, int r) {
        if(l<r){
            
            int mid = ((l+r)/2);
            
            mergeSort(arr,l,mid);
            mergeSort(arr,mid+1,r);
            
            merge(arr,l,mid,r);
        }
    }
    public int[] sortArray(int[] nums) {
        mergeSort(nums,0,nums.length-1);
        return nums;
    }
}