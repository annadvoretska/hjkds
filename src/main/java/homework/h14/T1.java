package homework.h14;

// base
// https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/description/

public class T1 {

  public String removeDuplicates(String s) {

    StringBuilder stack = new StringBuilder();

    for (char c : s.toCharArray()) {

      if (stack.length() > 0 && stack.charAt(stack.length() - 1) == c) {

        stack.deleteCharAt(stack.length() - 1);

      } else {

        stack.append(c);
      }
    }

    return stack.toString();
  }

  public static void main(String[] args) {

    T1 solution = new T1();

    String s = "abbaca";

    System.out.println(solution.removeDuplicates(s));
  }
}
