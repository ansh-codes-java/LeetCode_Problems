class Solution {
    void rev(int[] arr, int p, int q){
        while(p<q){
            int temp = arr[p];
            arr[p] = arr[q];
            arr[q] = temp;
            p++;
            q--;
        }
    }
    public void nextPermutation(int[] arr) {
        int piv  = -1;
        for(int i = arr.length-2; i >= 0; i--){
            if(arr[i]<arr[i+1]){
                piv = i;
                break;
            }
        }
        
        if(piv == -1) 
            rev(arr,0,arr.length-1);
        
        else{
            int succ = 0;
            for(int i = arr.length-1; i > piv; i--){
                if(arr[i]>arr[piv]){
                    succ = i;
                    break;
                }
            }
        
            int temp = arr[succ];
            arr[succ] = arr[piv];
            arr[piv] = temp;
        
            rev(arr,piv+1,arr.length-1);
        }
    }
}