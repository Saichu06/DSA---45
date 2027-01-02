public class dutchFlag {
    public void sortZeroOneTwo(int[] nums) {
        int left = 0;
        int mid = 0;
        int n = nums.length;
        int right = n - 1;
        while (mid <= right) {
            // 0
            if (nums[mid] == 0) {
                swap(nums, left, mid);
                left++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, right, mid);
                right--;
            }
        }
    }

    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
