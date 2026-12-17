package homework.h16;

// base
// https://leetcode.com/problems/find-the-town-judge/description/

public class T2 {

  public int findJudge(int n, int[][] trust) {

    int[] trustedBy = new int[n + 1];
    int[] trusts = new int[n + 1];

    for (int[] relation : trust) {

      int a = relation[0];
      int b = relation[1];

      trusts[a]++;
      trustedBy[b]++;
    }

    for (int person = 1; person <= n; person++) {

      if (trusts[person] == 0 && trustedBy[person] == n - 1) {

        return person;
      }
    }

    return -1;
  }

  public static void main(String[] args) {

    T2 solution = new T2();

    int n = 3;

    int[][] trust = {
      {1, 3},
      {2, 3}
    };

    System.out.println(solution.findJudge(n, trust));
  }
}
