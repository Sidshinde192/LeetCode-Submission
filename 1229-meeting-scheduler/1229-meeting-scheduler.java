class Solution {
    public List<Integer> minAvailableDuration(int[][] slots1, int[][] slots2, int duration) {

        if(slots1.length == 0 || slots2.length == 0){
            return new ArrayList<>();
        }

        Arrays.sort(slots1, (a1, b1) -> a1[0] - b1[0]);

        Arrays.sort(slots2, (a1, b1) -> a1[0] - b1[0]);

        int a = 0;
        int b =0;

        while(true){
            int lastStart = Math.max(slots1[a][0], slots2[b][0]);
            int firstEnd = Math.min(slots1[a][1], slots2[b][1]);

            if(firstEnd - lastStart >= duration){
                List<Integer> output = new ArrayList<>();
                output.add(lastStart);
                output.add(lastStart + duration);
                return output;
            }
            else{
                if(slots1[a][1] == firstEnd){
                    a++;
                }
                if(slots2[b][1] == firstEnd){
                    b++;
                }
                if(a == slots1.length){
                    break;
                }
                if(b == slots2.length){
                    break;
                }
            }
        }

        return new ArrayList<>();
        
    }
}