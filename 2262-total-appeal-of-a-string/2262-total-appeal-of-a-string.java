class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long total = 0;
        int[] last = new int[26];
        Arrays.fill(last, -1);
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            total += (long) (i - last[c]) * (n - i);
            last[c] = i;
        }
        return total;
    }
}