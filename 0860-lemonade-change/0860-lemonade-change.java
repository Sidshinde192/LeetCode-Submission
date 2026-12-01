class Solution {
    public boolean lemonadeChange(int[] bills) {
        if(bills[0] == 10 || bills[0] == 20){
            return false;
        }

        int bill5 =0;
        int bill10 =0;

        for(int i =0; i< bills.length;i++){
            if(bills[i] == 5){
                bill5++;
            }
            else if(bills[i] == 10){
                if(bill5 > 0){
                    bill5--;
                    bill10++;
                }
                else{
                    return false;
                }
            }
            else{
                if(bill5 > 0 && bill10 > 0){
                    bill5--;
                    bill10--;
                }
                else if(bill5 > 2){
                    bill5 -= 3;
                }
                else{
                    return false;
                }
            }
        }
        return true;
    }
}