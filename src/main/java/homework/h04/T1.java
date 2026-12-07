package homework.h04;

// base
// https://leetcode.com/problems/plus-one/
public class T1 {
  public int hammingDistance(int x, int y) {
        return Integer.bitCount(x ^ y);
    }
}
