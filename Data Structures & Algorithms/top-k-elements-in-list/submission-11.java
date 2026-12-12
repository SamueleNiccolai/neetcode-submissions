class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<List<Integer>> helper= new ArrayList<>();
        for(int i = 0; i<=nums.length; i++){
            helper.add(new ArrayList<>());
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i<nums.length;i++){
            int key = nums[i];
            map.put(key, map.getOrDefault(nums[i],0) +1);
        }
        for(Map.Entry<Integer,Integer> es : map.entrySet()){
            helper.get(es.getValue()).add(es.getKey());
        }
        int count = 0;
        int[] result = new int[k];
        for(int j = nums.length; j >= 0; j--){
            List<Integer> arrayTarget = helper.get(j);
            if(arrayTarget.size() == 0) continue;
            for(int m = 0; m < arrayTarget.size(); m++){
                result[count] = helper.get(j).get(m);
                count++;
                if(count>=k) return result;
            }
        }
        return result;
    }
}
