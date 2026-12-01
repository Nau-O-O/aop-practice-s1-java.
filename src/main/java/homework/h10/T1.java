package homework.h10;
import java.util.ArrayList;
import java.util.List;

// base
// https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/
public class T1 {
    public char kthCharacter(int k) {
        StringBuilder word = new StringBuilder("a");

        while (word.length() < k) {
            int currentLength = word.length();
            for (int i = 0; i < currentLength; i++) {
                char nextChar = (char) (word.charAt(i) + 1);
                word.append(nextChar);
            }
        }

        return word.charAt(k - 1);
    }
}