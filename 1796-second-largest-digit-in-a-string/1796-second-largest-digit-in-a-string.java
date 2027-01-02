class Solution {
    public int secondHighest(String s) {

        char c[] = s.toCharArray();

        int m1 = -1;
        int m2 = -1;
        int val=0;
       

        for (int i = 0; i < s.length(); i++) {

            if (Character.isDigit(c[i])) {

                val=Integer.parseInt(""+c[i]);


                if(val==m1 || val==m2)
                    continue;

                if(val>m1){
                    m2=m1;
                    m1=val;
                }
                else if(val>m2){
                    
                    m2=val;
                }


            }

        }

       
        return m2;

    }
}