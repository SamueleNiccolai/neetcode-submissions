class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<List<Integer>> helper = new ArrayList<>();
        for(int i = 0; i<= nums.length; i++){
            helper.add(new ArrayList<>());
        }
        Map<Integer,Integer>map = new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            helper.get(entry.getValue()).add(entry.getKey());
        }
        int[] result = new int[k];
        int count = 0;
        for(int i = nums.length; i >= 0; i--){
            for(int j = 0; j < helper.get(i).size(); j++){
                result[count] = helper.get(i).get(j);
                count++;
                if(count == k) return result;
            }
        }
        return result;        
    }
}
