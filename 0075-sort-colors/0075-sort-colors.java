class Solution {
     public void swap(int i, int j, int[] arr){
        int temp = arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public void sortColors(int[] arr) {
        int lo = 0;
        int mid = 0; 
        int hi = arr.length-1;
        while(mid<=hi){
            if(arr[mid]==0){
                swap(lo,mid,arr);
                lo++;
                mid++;
            }
            else if(arr[mid]==2){
                swap(mid,hi,arr);
                hi--;
            }
            else{
                mid++;
            }
        }
    }
}