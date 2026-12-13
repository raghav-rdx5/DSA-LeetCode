class Solution {
    public int removeDuplicates(int[] nums) 
    {
        int a=0,un=1,b=1;
        while(b<nums.length)
        {
            if(nums[b]==nums[b-1])
            {
                b++;
                continue;
            }
            nums[a+1]=nums[b];
            a++;
            un++;
            b++;
        }
        return un;
    }
}