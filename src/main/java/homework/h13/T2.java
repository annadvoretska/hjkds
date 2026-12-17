package homework.h13;

// base
// https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/

public class T2 {

  public int maximumCount(int[] nums) {

    int positive = 0;
    int negative = 0;

    for (int num : nums) {

      if (num > 0) {
        positive++;
      } else if (num < 0) {
        negative++;
      }
    }

    return Math.max(positive, negative);
  }

  public static void main(String[] args) {

    T2 solution = new T2();

    int[] nums = {-2, -1, -1, 1, 2, 3};

    System.out.println(solution.maximumCount(nums));
  }
}
