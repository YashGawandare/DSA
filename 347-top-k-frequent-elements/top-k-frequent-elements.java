import java.util.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n=nums.length;
        Map<Integer,Integer> map=new HashMap<>();
        List<Map.Entry<Integer,Integer>> list = new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
       
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            list.add(entry);
            list.sort((a,b)->b.getValue()-a.getValue());
        }
        int[] arr =new int[k];
        for(int i=0;i<k;i++){
            arr[i]=list.get(i).getKey();
        }
        return arr;
    }
}