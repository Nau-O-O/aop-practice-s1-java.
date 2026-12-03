package homework.h02;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 sol = new T1();

  @Test
  void preservesNumberWithoutTrailingZero() {
    assertThat(sol.isSameAfterReversals(526)).isTrue();
  }

  @Test
  void dropsTrailingZeros() {
    assertThat(sol.isSameAfterReversals(1800)).isFalse();
  }

  @Test
  void preservesZero() {
    assertThat(sol.isSameAfterReversals(0)).isTrue();
  }
}
