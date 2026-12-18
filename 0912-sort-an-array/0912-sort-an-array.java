class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums);
        return nums;
    }
    public void mergeSort(int arr[]) {
        int n = arr.length; 
        if(n==1) return;
        int mid = (n/2);
        int[] a = new int[mid];
        int[] b = new int[n-mid];

        int idx=0;
        for(int i=0; i<a.length; i++) a[i]=arr[idx++];
        for(int i=0; i<b.length; i++) b[i]=arr[idx++];
        
        mergeSort(a);
        mergeSort(b);
        merge(arr,a,b);
    }
    public void merge(int[] arr, int[] a, int[] b){
        int i=0; int j=0; int k=0;
        while((i<a.length) && (j<b.length)){
            if(a[i]<b[j]) arr[k++]=a[i++];
            else arr[k++]=b[j++];
        }
        while(i<a.length) arr[k++]=a[i++];
        while(j<b.length) arr[k++]=b[j++];
    }          
    /*   I- Method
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
    }*/
}