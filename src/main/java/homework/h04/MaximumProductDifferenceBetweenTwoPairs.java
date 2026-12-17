package homework.h04;

// base
// https://leetcode.com/problems/maximum-product-difference-between-two-pairs/description/

public class MaximumProductDifferenceBetweenTwoPairs {
  public int maxProductDifference(int[] nums) {
    int max1 = 0;
    int max2 = 0;
    int min1 = Integer.MAX_VALUE;
    int min2 = Integer.MAX_VALUE;

    for (int x : nums) {
      if (x > max1) {
        max2 = max1;
        max1 = x;
      } else if (x > max2) {
        max2 = x;
      }

      if (x < min1) {
        min2 = min1;
        min1 = x;
      } else if (x < min2) {
        min2 = x;
      }
    }

    return max1 * max2 - min1 * min2;
  }
}
