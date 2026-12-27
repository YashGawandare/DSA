class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] arr=s.toCharArray();
        int n= arr.length;
        int i=0;
        int count=0;
        if(n==1) return 1;
        int max=0;
        while(i<n){
            Set<Character> set=new HashSet<>();
            count =0;
            for(int j=i;j<n;j++){
                if(set.contains(arr[j])){
                     break;
                }
                set.add(arr[j]);
                count++;
            }
             max=Math.max(count,max);
            i++;
        }
        return max;
    }
}