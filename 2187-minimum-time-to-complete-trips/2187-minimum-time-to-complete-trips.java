class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        long left = 1;
        int max =0;
        for(int t : time){
            max = Math.max(max, t);

        }
        long right = (long) max * totalTrips;


        while(left <= right){
            long mid = left + (right - left)/2;

            if(timeEnough(time, mid, totalTrips)){
                right = mid-1;
            }
            else{
                left = mid+1;
            }
        }

        return left;
    }

    public boolean timeEnough(int [] time, long givenTime, int totalTrips){
        long actualTrips = 0;

        for(int t : time){
            actualTrips += givenTime / t;
        }

        return actualTrips >= totalTrips;
    }
}