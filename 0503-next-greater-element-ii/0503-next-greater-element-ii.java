class Solution {
    
    
    //brtute force
    public int[] nextGreaterElements(int[] nums) {
        

        boolean round2=false;

        int ans[]=new int[nums.length];

        for(int i=0;i<nums.length;i++)
        {


            for(int j=i+1; ;j++)
            {

                if(j==nums.length){
                    j=j%nums.length;
                    round2=true;
                }


                if(j==i && round2==true){
                    ans[i]=-1;
                    break;
                }


                if(nums[j]>nums[i]){
                    ans[i]=nums[j];
                    break;
                }


            }



        }

        return ans;


    }
}