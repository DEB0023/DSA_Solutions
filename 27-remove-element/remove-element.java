class Solution {
    public int removeElement(int[] nums, int val) {
        int count=0;
        // int []arr=new int[nums.length];
        // for(int i=0;i<nums.length;i++)
        // {
        //     if(nums[i]==val)
        //     {
        //         nums[i]=0;
        //     }
        // }
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]!=val)
            {
                // count++;
                nums[count]=nums[i];
                                count++;

            }
        }
        // nums=arr;
    return count;
    }
}