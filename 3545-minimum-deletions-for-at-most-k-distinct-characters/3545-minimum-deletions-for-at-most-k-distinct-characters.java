class Solution {
    int ans;
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        int[] arr = new int[16];
        int n = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                arr[n++] = freq[i];
            }
        }
        ans = s.length();
        solve(arr, n, 0, 0, 0, k);
        return ans;
    }
    void solve(int[] arr, int n, int idx, int count,
               int del, int k) {
        if (count > k) {
            return;
        }
        if (idx == n) {
            ans = Math.min(ans, del);
            return;
        }
        solve(arr, n, idx + 1, count + 1, del, k);
        solve(arr, n, idx + 1, count, del + arr[idx], k);
    }
}
