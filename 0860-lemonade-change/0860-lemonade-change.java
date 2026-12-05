class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five=0;
        int ten=0;
        int twty=0;

        int len=bills.length;

        for(int i=0;i<len;i++){
            if(bills[i]==5){
                five++;
            }
            else if(bills[i]==10){

                if(five<=0){
                    return false;
                }
                else{
                    five--;
                    ten++;
                }
            }
            else if(bills[i]==20){
                if(ten<=0){
                    if(five<3){
                        return false;
                    }
                    else if(five>=3){
                        five-=3;
                        twty++;
                    }
                }
                else{
                    if(five<=0){
                        return false;
                    }
                    else{
                        if(five>=1){
                            ten--;
                            five--;
                            twty++;
                        }
                    }
                }
            }
        }
        return true;
    }
}