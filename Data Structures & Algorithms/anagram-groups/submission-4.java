class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // mappa di sort dei charachter, lista delle parole
        // ritorno una lista con tutte le liste
        List<List<String>> result = new ArrayList<>();
        Map<String,List<String>> helper = new HashMap<>();
        for(int i = 0; i < strs.length; i++){
            String s = strs[i];
            char[] c = s.toCharArray();
            Arrays.sort(c);
            helper.computeIfAbsent(new String(c), x -> new ArrayList<>()).add(s);
        }
        result.addAll(helper.values());
        return result;
    }
}
