class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        

        int seconds=0;

        

        int i=0;

        while(i<tickets.length)
        {

            int val=tickets[i];

            if(val==0){
                
                if(i==tickets.length-1){
                    i=0;
                    continue;
                }
    
                i++;
                continue;
            }
            val--;
            tickets[i]=val;

            if(i==k && tickets[i]==0){
                seconds++;
                break;
            }

            if(i==tickets.length-1){
                i=0;
                seconds++;
            }
            else{
                i++;
                seconds++;
            }



        }

        return seconds;

    }
}