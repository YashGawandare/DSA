class Solution {
    public int characterReplacement(String s, int k) {
        int[] occurence=new int[26];
        int maxOccurence=0;
        int n=s.length();
        int ans=0;
        int right=0;
        int left=0;
        for(right=0;right<n;right++){
            maxOccurence=Math.max(maxOccurence,++occurence[s.charAt(right)-'A']);
            if(right-left+1-maxOccurence>k){
                occurence[s.charAt(left)-'A']--;
                left++;
            }
            ans=Math.max(ans,right-left+1);
        }
        
        return ans;
    }
}