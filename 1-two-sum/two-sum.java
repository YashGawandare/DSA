class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        int i=0;
        int[] arr={0,1};
        while(i<n){
            for(int j=i+1;j<n;j++){
                if(nums[i]+nums[j]==target)
                {
                    arr[0]=i;
                    arr[1]=j;
                    return arr;
                }
            }
            i++;
        }
        return arr;
    }
}