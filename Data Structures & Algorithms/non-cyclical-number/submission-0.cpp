class Solution {
public:
    int helper(int x){
        int sum = 0;
        while (x) {
            int y = x % 10;
            sum = sum + y * y;
            x /= 10;
        }
        return sum;
    }
    bool isHappy(int n) {
        if (n == 1) return true;
        map<int, int> bruh;
        while (n != 1) {
            int x = helper(n);
            if (bruh[x] != 0) return false;
            bruh[x] = 1;
            n = x;
        }
        return true;
    }
};
