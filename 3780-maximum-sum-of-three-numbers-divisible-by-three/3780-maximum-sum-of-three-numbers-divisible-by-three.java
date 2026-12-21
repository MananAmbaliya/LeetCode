
import java.util.*;

class Solution {
    public int maximumSum(int[] nums) {

        int n = nums.length;
        int ans = 0;

        Arrays.sort(nums);

        ArrayList<Integer> a = new ArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();
        ArrayList<Integer> c = new ArrayList<>();

     
        for (int i = 0; i < n; i++) {

            if (nums[i] % 3 == 0) {
                a.add(nums[i]);
            }
            else if (nums[i] % 3 == 1) {
                b.add(nums[i]);
            }
            else {
                c.add(nums[i]);
            }
        }

  
        if (a.size() >= 3) {
            int sum = a.get(a.size()-1)
                    + a.get(a.size()-2)
                    + a.get(a.size()-3);

            ans = Math.max(ans, sum);
        }

        if (b.size() >= 3) {
            int sum = b.get(b.size()-1)
                    + b.get(b.size()-2)
                    + b.get(b.size()-3);

            ans = Math.max(ans, sum);
        }


        if (c.size() >= 3) {
            int sum = c.get(c.size()-1)
                    + c.get(c.size()-2)
                    + c.get(c.size()-3);

            ans = Math.max(ans, sum);
        }

  
        if (a.size() >= 1 && b.size() >= 1 && c.size() >= 1) {

            int sum = a.get(a.size()-1)
                    + b.get(b.size()-1)
                    + c.get(c.size()-1);

            ans = Math.max(ans, sum);
        }

        return ans;
    }
}
