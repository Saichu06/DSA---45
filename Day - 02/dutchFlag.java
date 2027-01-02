public class dutchFlag {
    public void sortZeroOneTwo(int[] nums) {
        int left = 0;
        int mid = 0;
        int n = nums.length;
        int right = n - 1;
        while (mid <= right) {
            // 0
            switch (nums[mid]) {
                case 0 -> {
                    swap(nums, left, mid);
                    left++;
                    mid++;
                }
                case 1 -> mid++;
                default -> {
                    swap(nums, right, mid);
                    right--;
                }
            }
        }
    }

    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
