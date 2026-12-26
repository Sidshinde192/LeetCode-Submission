class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int [] bulb = new int[101];

        for(int i =0; i< bulbs.size();i++){
            int val = bulbs.get(i);
            if(bulb[val] == 0){
                bulb[val] = 1;
            }
            else{
                bulb[val] =0;
            }
        }

        List<Integer> ans = new ArrayList<>();

        for(int i =0; i< bulb.length;i++){
            if(bulb[i] == 1){
                ans.add(i);
            }
        }
        return ans;
    }
}