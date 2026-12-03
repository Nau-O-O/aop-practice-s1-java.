package homework.h02;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 sol = new T2();

  @Test
  void reducesMultipleDigits() {
    assertThat(sol.addDigits(38)).isEqualTo(2);
  }

  @Test
  void keepsZero() {
    assertThat(sol.addDigits(0)).isZero();
  }

  @Test
  void handlesLargestInt() {
    assertThat(sol.addDigits(Integer.MAX_VALUE)).isOne();
  }
}
