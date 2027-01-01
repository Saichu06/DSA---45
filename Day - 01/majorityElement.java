public class majorityElement {
    // public int majorityElement(int[] nums) {
    // Arrays.sort(nums);
    // int count = 1;
    // int num = nums[0];
    // int n = nums.length;
    // for (int i = 1; i < n; i++) {
    // if (num == nums[i]) {
    // count++;
    // } else {
    // count = 1;
    // num = nums[i];
    // }
    // if (count > n / 2) {
    // return num;
    // }
    // }

    // return -1;
    // }

    // Most efficient Solution
    public int majorityEle(int[] nums) {
        int count = 0;
        int num = 0;

        for (int curr : nums) {
            if (count == 0) {
                num = curr;
                count = 1;
            } else if (curr == num) {
                count++;
            } else {
                count--;
            }
        }

        return num;
    }
}
