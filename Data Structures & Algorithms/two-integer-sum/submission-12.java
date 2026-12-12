class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[][] helper = new int[nums.length][2];
        for(int i = 0; i < nums.length; i++) {
            helper[i][0] = nums[i];
            helper[i][1] = i;
        }
        Arrays.sort(helper, Comparator.comparingInt(a -> a[0]));
        int start = 0;
        int end = nums.length - 1;

        while(start < end){
            int sum = helper[start][0] + helper[end][0];
            if(sum == target) {
                return new int[]{Math.min(helper[start][1], helper[end][1]), Math.max(helper[start][1], helper[end][1])};
            }
            if(sum > target) {
                end--;
            } else {
                start++;
            }
        }



        return new int[2];
    }
}
