package homework.h06;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 sol = new T1();

  @Test
  void acceptsReorderedLetters() {
    assertThat(sol.isAnagram("anagram", "nagaram")).isTrue();
  }

  @Test
  void rejectsDifferentLetterCounts() {
    assertThat(sol.isAnagram("aab", "abb")).isFalse();
  }

  @Test
  void rejectsStringsOfUnequalLength() {
    assertThat(sol.isAnagram("a", "ab")).isFalse();
  }
}
