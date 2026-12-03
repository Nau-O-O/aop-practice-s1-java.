package homework.h08;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 sol = new T1();

  @Test
  void findsLongestRunAtEnd() {
    assertThat(sol.findMaxConsecutiveOnes(new int[] {1, 1, 0, 1, 1, 1})).isEqualTo(3);
  }

  @Test
  void handlesNoOnes() {
    assertThat(sol.findMaxConsecutiveOnes(new int[] {0, 0})).isZero();
  }

  @Test
  void countsOnlyOneElement() {
    assertThat(sol.findMaxConsecutiveOnes(new int[] {1})).isOne();
  }
}
