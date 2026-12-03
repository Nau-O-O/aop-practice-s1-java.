package homework.h06;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 sol = new T2();

  @Test
  void ignoresPunctuationAndCase() {
    assertThat(sol.isPalindrome("A man, a plan, a canal: Panama")).isTrue();
  }

  @Test
  void comparesDigitsAndLetters() {
    assertThat(sol.isPalindrome("0P")).isFalse();
  }

  @Test
  void ignoresInputWithoutLettersOrDigits() {
    assertThat(sol.isPalindrome(" ")).isTrue();
  }
}
