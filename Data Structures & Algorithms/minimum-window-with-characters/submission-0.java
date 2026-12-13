class Solution {
    public String minWindow(String s, String t) {
        String result = null;
        int[] needed = new int[128];
        for (char c : t.toCharArray()) {
            needed[c]++;
        }
        int missing = t.length();
        int start = 0;
        int end = 0;
        while (end < s.length()) {
            if (needed[s.charAt(end)] > 0) {
                missing--;
            }
            needed[s.charAt(end)]--;
            while (missing == 0) {
                if (result == null)
                    result = s.substring(start, end + 1);
                else
                    result = end - start < result.length() ? s.substring(start, end + 1) : result;
                needed[s.charAt(start)]++;
                if (needed[s.charAt(start)] > 0) {
                    missing++;
                }
                start++;
            }
            end++;
        }
        return result == null ? "" : result;
    }
}
