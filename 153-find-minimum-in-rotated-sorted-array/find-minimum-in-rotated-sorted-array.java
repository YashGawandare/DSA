class Solution {
    public int findMin(int[] nums) {
        Arrays.sort(nums);
        int n =nums.length;
        int start=0;
        int target=Integer.MAX_VALUE;
        int end=n-1;
        for(int p:nums){
            target=Math.min(p,target);
        }

        // while(start<=end){
        //     int mid=start+(end-start)/2;
        //     if(mid==target){

        //     }
        // }
        return target;
        
    }
}