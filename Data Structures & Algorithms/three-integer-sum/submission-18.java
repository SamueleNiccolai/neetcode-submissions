class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
        for(int i = 0; i< nums.length-2; i++) {
            if(i > 0 && nums[i] == nums[i-1]) continue;
            int start = i+1;
            int end = nums.length-1;
            System.out.println("Before While Loop");
            System.out.println(String.format("i:%s, start:%s, end:%s, result:%s", i, start, end, result));
            System.out.println("Into While Loop");
            while(start < end){
                int sum = nums[start] + nums[end] + nums[i];
                if(sum == 0) {            
                    System.out.println(String.format("FOUND A RESULT -> i:%s, start:%s, end:%s, result:%s", i, start, end, result));
                    result.add(List.of(nums[start], nums[end], nums[i]));
                    start++;
                    while(nums[start] == nums[start -1] && start < end) {
                        start++;
                    }
                    continue;
                }
                if(sum < 0) {
                    start++;
                } else {
                    end--;
                }
            }
        }
        return result;
    }
}
