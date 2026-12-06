class Solution {
    public boolean searchInRow(int[][] matrix, int target,int row, int size){
        int st = 0;
        int end = size-1;
        while(st<=end){
            int mid = st+(end-st)/2;
            if(matrix[row][mid]==target) return true;
            else if (matrix[row][mid]<target) st=mid+1;
            else end = mid-1;
        }
        return false;
    }
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int strrow = 0;
        int endrow = m-1;
        while(strrow<=endrow){
            int mid = strrow+(endrow-strrow)/2;
            if(matrix[mid][0]<=target && target<=matrix[mid][n-1]) return searchInRow(matrix,target,mid,n);
            else if(matrix[mid][n-1]<target) strrow=mid+1;
            else endrow=mid-1;
        }
        return false;
    }
}