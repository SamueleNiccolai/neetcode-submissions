class Solution {
    public int maxArea(int[] heights) {
        int result = 0;
        int start = 0;
        int end = heights.length-1;
        while(start < end){
            int volume = (end-start) * Math.min(heights[start], heights[end]);
            result = result > volume ? result:volume;
            if(heights[start] <= heights[end]) 
                start++;
            else 
                end--;
        }
        return result;
    }
}
