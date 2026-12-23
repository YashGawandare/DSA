class Solution {
    public boolean isPalindrome(String s) {
         String str1=s.replaceAll("[^A-Z0-9a-z]","").toLowerCase();
         StringBuilder str2=new StringBuilder(str1);
         String reverse=str2.reverse().toString();
         return str1.equals(reverse);
    }
}