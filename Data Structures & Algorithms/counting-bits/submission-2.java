class Solution {
    public int hammingWeight(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return n%2 + hammingWeight(n/2);
    }
    public int[] countBits(int n) {
        int[] rez = new int[n + 1];
        for (int  i = 0; i <= n; ++i) {
            rez[i] = hammingWeight(i);
        }
        return rez;
    }
}
