class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0;
        for(int i=0; i<nums.length; i++){
            int a=nums[i], b=nums[i];
            for(int j=i; j<nums.length; j++){
                if(a>nums[j])a=nums[j];
                if(b<nums[j])b=nums[j];
                ans+=(b-a);
            }
        }
        return ans;
    }
}