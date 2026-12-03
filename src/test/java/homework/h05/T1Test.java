package homework.h05;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 sol = new T1();

  @Test
  void usesTwoLargestAndTwoSmallest() {
    assertThat(sol.maxProductDifference(new int[] {5, 6, 2, 7, 4})).isEqualTo(34);
  }

  @Test
  void handlesEqualValues() {
    assertThat(sol.maxProductDifference(new int[] {4, 4, 4, 4})).isZero();
  }

  @Test
  void usesRepeatedExtremes() {
    assertThat(sol.maxProductDifference(new int[] {4, 2, 5, 9, 7, 4, 8})).isEqualTo(64);
  }
}
