import java.util.*;

public class majorityElement2 {
    public List<Integer> majorityElementTwo(int[] nums) {
        int cand1 = nums[0];
        int cand2 = nums[0];

        int count1 = 0;
        int count2 = 0;

        for (int num : nums) {
            if (num == cand1)
                count1++;
            else if (num == cand2)
                count2++;
            else if (count1 == 0) {
                count1 = 1;
                cand1 = num;
            } else if (count2 == 0) {
                count2 = 1;
                cand2 = num;
            } else {
                count1--;
                count2--;
            }
        }

        int verified1 = 0;
        int verified2 = 0;

        for (int num : nums) {
            if (num == cand1)
                verified1++;
            else if (num == cand2)
                verified2++;
        }

        List<Integer> ans = new ArrayList<>();
        int n = nums.length;

        if (verified1 > n / 3)
            ans.add(cand1);

        if (cand2 != cand1 && verified2 > n / 3)
            ans.add(cand2);

        return ans;

    }
}
