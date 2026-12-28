class Solution {
    public int[] rowAndMaximumOnes(int[][] arr) {
    int n = arr.length;
    int m = arr[0].length;
    int[] ans = new int[n];
    Arrays.fill(ans,m);
    
    for (int i = 0; i < n; i++) {
        int st = 0;
        int end = m-1;
        Arrays.sort(arr[i]);
        if(arr[i][m-1]==0) continue;
      while (st <= end) {
        int mid = st + (end - st) / 2;

        if (arr[i][mid] >= 1){
          ans[i] = mid;
          end = mid-1;
        }  
        else if (arr[i][mid] == 0)
          st = mid + 1;
      }
    }
    int result = 0;
    int comp = 0;
    for(int i=0; i<ans.length; i++){
        if(m-ans[i]>comp){ 
            result = i;
            comp=m-ans[i];
        }
    }

    int[] mat = new int[2];
    mat[0]=result; mat[1]=comp;
    return mat;
    }
}