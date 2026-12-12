class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> helper = new HashMap<>();
        for(int i = 0; i< nums.length; i++){
            int delta = target - nums[i];
            helper.put(delta, i);
        }   
        System.out.println(helper); 
        for(int i = 0; i< nums.length; i++){
            if(helper.containsKey(nums[i]) && i != helper.get(nums[i])){
                return new int[]{Math.min(i, helper.get(nums[i])), Math.max(i,helper.get(nums[i]))};
            }
        }
        System.out.println(helper);
        return new int[2];
    }
}
