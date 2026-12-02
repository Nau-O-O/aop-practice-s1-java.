package homework.h10;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 sol = new T2();

  @Test
  void reversesCharactersInPlace() {
    char[] chars = "hello".toCharArray();
    sol.reverseString(chars);
    assertThat(chars).containsExactly('o', 'l', 'l', 'e', 'h');
  }

  @Test
  void keepsSingleCharacter() {
    char[] chars = {'x'};
    sol.reverseString(chars);
    assertThat(chars).containsExactly('x');
  }
}
