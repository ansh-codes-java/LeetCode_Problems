class Solution {
    public void rotate(int[][] matrix) {
        for (int i = 1; i < matrix.length; i++) {
            for (int j = 0; j < i; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length / 2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][matrix.length - 1 - j];
                matrix[i][matrix.length - 1 - j] = temp;
            }
        }
    }

    public boolean findRotation(int[][] matrix, int[][] target) {
        if (matrix.length != target.length || matrix[0].length != target[0].length)
            return false;
            boolean ans = true;
        for (int k = 0; k < 4; k++) {
            ans = true;
            rotate(matrix);
            for (int i = 0; i < matrix.length; i++) {
                
                for (int j = 0; j < matrix.length; j++) {
                    if (matrix[i][j] != target[i][j]){
                        ans = false;
                        break;
                    }
                }
            }
            if(ans == true) break;
        }
        return ans;
    }
}