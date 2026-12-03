package homework.h14;

// https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/
public class T1 {
  public String removeDuplicates(String text) {
    StringBuilder remaining = new StringBuilder();
    for (int i = 0; i < text.length(); i++) {
      char current = text.charAt(i);
      int lastIndex = remaining.length() - 1;
      if (lastIndex >= 0 && remaining.charAt(lastIndex) == current) {
        remaining.deleteCharAt(lastIndex);
      } else {
        remaining.append(current);
      }
    }
    return remaining.toString();
  }
}
