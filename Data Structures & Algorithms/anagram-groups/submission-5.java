class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        Map<String,List<String>> map = new HashMap<>();
        for(int i = 0; i<strs.length;i++){
            char[] helper = strs[i].toLowerCase().toCharArray();
            int[] key = new int[26];
            for(int j = 0; j<helper.length;j++){
                key[helper[j] - 'a']++;
            } 
            map.computeIfAbsent(Arrays.toString(key), x -> new ArrayList<>()).add(strs[i]);
        }
        result.addAll(map.values());
        return result;
    }
}
