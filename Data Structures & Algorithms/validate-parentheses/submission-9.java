class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> map = new HashMap<>();
        map.put(')','(');
        map.put(']','[');
        map.put('}','{');
        List<Character> heap = new ArrayList<>();
        for(char c : s.toCharArray()){
            if(map.containsKey(c)){
                if(!heap.isEmpty() && heap.get(heap.size() - 1).equals(map.get(c))){
                    heap.remove(heap.size() -1);
                    continue;
                } else {
                    return false;
                }
            }
            heap.add(c);
        }
        return heap.isEmpty();
    }
}
