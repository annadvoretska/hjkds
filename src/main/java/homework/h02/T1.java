package homework.h02;

// base
// https://leetcode.com/problems/add-digits/description/
public class T1 {
  public int addDigits(int num) {
        System.out.println("num = " + num);

        while (num >= 10) {
            int digit_sum = 0;

            digit_sum = digit_sum + (num % 10);
            num = num / 10;

            digit_sum = num + digit_sum;
            num = digit_sum;

            if (num < 10) {
                return digit_sum;
            }
        }

        return num;
}
