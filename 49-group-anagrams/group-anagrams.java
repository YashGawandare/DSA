class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        int n= strs.length;
        for(int i=0;i<n;i++){
            char[] arr=strs[i].toCharArray();
            Arrays.sort(arr);
            map.putIfAbsent(new String(arr),new ArrayList<>());
            if(map.containsKey(new String(arr))){
                map.get(new String(arr)).add(strs[i]);
            }
        }
        List<List<String>> res=new ArrayList<>();
        res.addAll(map.values());
        return res;
    }
}