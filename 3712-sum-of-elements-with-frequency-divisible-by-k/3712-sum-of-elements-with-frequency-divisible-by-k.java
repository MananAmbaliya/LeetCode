
class Solution {
    public int sumDivisibleByK(int[] nums, int k) {
        int ans = 0;
        int feq[] = new int[101];

        for (int num : nums) {
            feq[num]++;
        }

        for (int i = 0; i < feq.length; i++) {
            if (feq[i] > 0 && feq[i] % k == 0) {
                ans += i * feq[i];
            }
        }

        return ans;
    }
}
