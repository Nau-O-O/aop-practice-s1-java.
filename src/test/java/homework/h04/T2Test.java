package homework.h04;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2.Solution sol = new T2().new Solution();

  @Test
  void flipsSignificantBits() {
    assertThat(sol.findComplement(5)).isEqualTo(2);
  }

  @Test
  void flipsAllOnesToZero() {
    assertThat(sol.findComplement(7)).isZero();
  }

  @Test
  void handlesLargestAllowedNumber() {
    assertThat(sol.findComplement(Integer.MAX_VALUE)).isZero();
  }
}
