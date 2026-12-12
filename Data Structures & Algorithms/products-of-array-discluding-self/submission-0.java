class Solution {
    public int[] productExceptSelf(int[] nums) {
        int len = nums.length;
        int[] h1 = new int[len];
        int[] h2 = new int[len]; 
        int[] result = new int[len]; 

        for(int j = len-1; j >= 0; j--) {
            if(j == len-1) {
                h1[j] = 1;
                continue;
            }
            h1[j]=nums[j+1] * h1[j+1];
        }
        for(int i = 0; i<len;i++){
            if(i == 0){
                h2[i]=  1;
                continue;
            }
            h2[i] = nums[i-1] * h2[i-1];
        }

        for(int i = 0; i<len;i++){
            result[i] = h1[i] * h2[i];
        }
        return result;
    }
}  
