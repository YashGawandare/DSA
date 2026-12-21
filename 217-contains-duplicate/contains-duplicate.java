class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set=new HashSet<>();
        int n= nums.length;
        set.add(nums[0]);
        for(int i=1;i<n;i++){
            if(set.contains(nums[i])){
                return true;
            }
            
                set.add(nums[i]);
            
        }
        return false;
    }
}