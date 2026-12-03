package homework.h04;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1.Solution sol = new T1().new Solution();

  @Test
  void countsDifferentBits() {
    assertThat(sol.hammingDistance(1, 4)).isEqualTo(2);
  }

  @Test
  void returnsZeroForEqualNumbers() {
    assertThat(sol.hammingDistance(8, 8)).isZero();
  }

  @Test
  void comparesEveryAllowedBit() {
    assertThat(sol.hammingDistance(0, Integer.MAX_VALUE)).isEqualTo(31);
  }
}
