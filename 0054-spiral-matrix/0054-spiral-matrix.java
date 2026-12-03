class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer> list = new ArrayList<>();
        int row = matrix.length;
        int col = matrix[0].length;
        int minr = 0;
        int minc = 0;
        int maxr = row-1;
        int maxc = col-1;
        while(minr<=maxr && minc<=maxc){
            for(int i = minc; i<=maxc; i++){
                list.add(matrix[minr][i]);
            }
            minr++;
            if(minr> maxr || minc>maxc) break;
            for(int i=minr;i<=maxr;i++){
                list.add(matrix[i][maxc]);
            }
            maxc--;
            if(minr> maxr || minc>maxc) break;
            for(int i=maxc;i>=minc;i--){
                list.add(matrix[maxr][i]);
            }
            maxr--;
            if(minr> maxr || minc>maxc) break;
            for(int i=maxr; i>=minr;i--){
                list.add(matrix[i][minc]);
            }
            minc++;
            if(minr> maxr || minc>maxc) break;
        }
        return list;
    }
}