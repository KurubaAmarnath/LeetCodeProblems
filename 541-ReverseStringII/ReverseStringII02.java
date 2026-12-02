class Solution {
    public String reverseStr(String s, int k) {
        char[] arr = s.toCharArray();
        int length = s.length();

        for (int i = 0; i < length; i += 2 * k) {
            int right = Math.min(i + k - 1, length - 1);
            for (int j = i; j < (i + right + 1) / 2; j++) {
                int temp = arr[j];
                arr[j] = arr[right - (j - i)];
                arr[right - (j - i)] = (char) temp;
            }
        }
        return new String(arr);
    }
}