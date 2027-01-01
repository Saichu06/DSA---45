
public class maxProductSubArrray {
    public int maxProduct(int[] nums) {
        int leftProduct = 1;
        int rightProduct = 1;
        int maxProd = nums[0];
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            leftProduct = leftProduct == 0 ? 1 : leftProduct;
            rightProduct = rightProduct == 0 ? 1 : rightProduct;

            leftProduct *= nums[i];
            rightProduct *= nums[n - i - 1];

            maxProd = Math.max(maxProd, Math.max(leftProduct, rightProduct));
        }

        return maxProd;
    }
}
