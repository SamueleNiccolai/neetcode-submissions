class Solution {
    public int[] productExceptSelf(int[] nums) {
        //nums[i-1] * nums[i+1] V i
        // step 1 -> 1, .. .. nums(i-1)     ->   1,  1, 2, 8
        // step 2 -> nums(i + 1) .. .. 1    -> 48, 24,  6, 1
        // step 3 -> nums[i-1] * nums[i+1]  -> 48, 24, 12, 8  
        int[] result = new int[nums.length];
        int[] h1 = new int[nums.length];
        h1[0] = 1;
        for(int i = 1; i < nums.length; i++){
            h1[i] = h1[i-1] * nums[i-1];
        }
        int[] h2 = new int[nums.length];
        h2[nums.length-1] = 1;
        for(int i = nums.length-2; i >= 0; i--){
            h2[i] = h2[i+1] * nums[i+1];
        } 

        for(int i = 0; i < nums.length; i++){
            result[i] = h1[i] * h2[i];
        }         
        return result;
    }
}  
