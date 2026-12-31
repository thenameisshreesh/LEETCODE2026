class Solution {


    //brute force

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        int ans[]=new int[nums1.length];

        HashMap<Integer,Integer> hs=new HashMap<>();


       for(int i=0;i<nums2.length;i++)
       {
            hs.put(nums2[i],i);
       }


       int se=0;
       int sei[]=new int[nums1.length];

       for(int i=0;i<nums1.length;i++)
       {

            se=nums1[i];
            sei[i]=hs.get(se);

       }

      
       boolean flg=false;

        for(int i=0;i<nums1.length;i++)
        {

            int findIndex=sei[i];

            int find=nums2[findIndex];

            flg=false;

            for(int j=findIndex+1;j<nums2.length;j++)
            {

                if(nums2[j]>find){
                    ans[i]=nums2[j];
                    flg=true;
                    break;
                }
                else
                    continue;

            }

            if(flg==false)
                ans[i]=-1;


        }

        return ans;

    }

















   /*public int[] nextGreaterElement(int[] nums1, int[] nums2) {


       int ans[]=new int[nums1.length];


        Stack<Integer> s=new Stack();


        HashMap<Integer,Integer> check =new HashMap<>();

        

        for(int i=nums2.length-1; i>=0 ;i--)
        {

            

            while (!s.isEmpty() && s.peek()<=nums2[i]) {

                s.pop();
                

            }
            
            if(s.isEmpty()){
                
                check.put(nums2[i],-1);
            }
            else
            {
               
                check.put(nums2[i],s.peek());
            }

            s.add(nums2[i]); 

            

        }


        for (int i=0;i<nums1.length;i++) {
            
            ans[i]=check.get(nums1[i]);

        }

        return ans;

    }*/
}