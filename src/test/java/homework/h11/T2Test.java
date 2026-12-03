package homework.h11;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 sol = new T2();

  @Test
  void findsMajorityAmongOtherValues() {
    assertThat(sol.majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2})).isEqualTo(2);
  }

  @Test
  void handlesSingleNegativeValue() {
    assertThat(sol.majorityElement(new int[] {-1})).isEqualTo(-1);
  }

  @Test
  void findsMajorityAfterDifferentFirstValue() {
    assertThat(sol.majorityElement(new int[] {2, 3, 3})).isEqualTo(3);
  }
}
