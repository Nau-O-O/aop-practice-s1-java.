package homework.h11;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 sol = new T1();

  @Test
  void findsMissingInteriorValue() {
    assertThat(sol.missingNumber(new int[] {3, 0, 1})).isEqualTo(2);
  }

  @Test
  void findsMissingUpperEndpoint() {
    assertThat(sol.missingNumber(new int[] {0, 1})).isEqualTo(2);
  }

  @Test
  void findsMissingZero() {
    assertThat(sol.missingNumber(new int[] {1})).isZero();
  }
}
