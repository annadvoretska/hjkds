package homework.h10;

//base
//https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/

public class T1 {
      public char kthCharacter(int k) {
        String word = "a";

        while (word.length() < k) {
            StringBuilder next = new StringBuilder();

            for (int i = 0; i < word.length(); i++) {
                char c = word.charAt(i);

                if (c == 'z') {
                    next.append('a');
                } else {
                    next.append((char)(c + 1));
                }
            }

            word += next.toString();
        }

        return word.charAt(k - 1);
    }
}
