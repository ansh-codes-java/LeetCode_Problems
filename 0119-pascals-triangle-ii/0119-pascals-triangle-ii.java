class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> list = new ArrayList<>();
        for(int i=0; i<=rowIndex; i++){
            List<Integer> ans = new ArrayList<>();
            for(int j=0; j<=i; j++){
                if(j==0 || j==i) ans.add(1);
                else ans.add(list.get(i-1).get(j)+list.get(i-1).get(j-1));
            }
            list.add(ans);
        }
        return list.get(rowIndex);
    }
}