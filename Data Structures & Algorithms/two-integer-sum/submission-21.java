class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];

        // Matrice n*Log(n)
        int len = nums.length;
        int[][] helper = new int[len][2];
        System.out.println(Arrays.deepToString(helper));
        for(int i = 0; i < len; i++){
            helper[i][0] = nums[i];
            helper[i][1] = i;
        }
        Arrays.sort(helper, Comparator.comparingInt(a -> a[0]));
        int start = 0;
        int end = len -1;
        while(start < end){
            int sum = helper[start][0] + helper[end][0];
            if(sum == target) {
                return new int[]{ Math.min(helper[start][1], helper[end][1]), 
                                Math.max(helper[start][1], helper[end][1])};
            }
            if(sum > target){
                end--;
            } else {
                start++;
            }
        }
        return result;
    }
}
