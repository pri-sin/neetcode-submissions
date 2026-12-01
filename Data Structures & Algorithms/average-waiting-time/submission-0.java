class Solution {
    public double averageWaitingTime(int[][] customers) {
        double timefree=0, waittime=0;

        for(int []customer:customers){
            if(timefree<customer[0]){
                waittime+=customer[1];
                timefree=customer[0]+customer[1];
            }else{
                waittime+=(timefree-customer[0])+customer[1];
                timefree+=customer[1];
            }
        }
        double avg=waittime/customers.length;
        return avg;
    }
}