class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> ans = new ArrayList<>();
        
        boolean[] bulb = new boolean[101];
        for(int ele : bulbs){
            bulb[ele] = !bulb[ele];
        }

        for(int i=0; i<bulb.length; i++){
            if(bulb[i]) ans.add(i);
        }
        return ans;
    }
}