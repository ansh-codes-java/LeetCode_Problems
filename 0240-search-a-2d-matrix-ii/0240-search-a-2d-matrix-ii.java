class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for(int i=0;i<matrix.length;i++){
            int lo = 0;
            int hi = matrix[0].length-1;
            while(lo<=hi){
                int mid = lo+(hi-lo)/2;
                if(matrix[i][mid]==target) return true;
                else if(matrix[i][mid]<target) lo=mid+1;
                else hi=mid-1;
            }
        }
        return false;
        // O(n+m)  time complexity
        // int i = 0;
        // int j = matrix[0].length - 1;
        // while (i < matrix.length && j >= 0) {
        //     if (matrix[i][j] == target)
        //         return true;
        //     else if (matrix[i][j] < target)
        //         i++;
        //     else
        //         j--;
        // }
        // return false;
    }
}