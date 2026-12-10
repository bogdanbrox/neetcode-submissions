class Solution {
    public int singleNumber(int[] nums) {
        int rez = 0;
        for (int i = 0; i < nums.length; ++i){
            rez = rez ^ nums[i];
        }
        return rez;
    }
}
