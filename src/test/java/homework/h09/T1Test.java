package homework.h09;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 sol = new T1();

  @Test
  void countsAllMatchingIndexPairs() {
    assertThat(sol.numIdenticalPairs(new int[] {1, 2, 3, 1, 1, 3})).isEqualTo(4);
  }

  @Test
  void handlesDistinctValues() {
    assertThat(sol.numIdenticalPairs(new int[] {1, 2, 3})).isZero();
  }

  @Test
  void countsEveryPairAmongEqualValues() {
    assertThat(sol.numIdenticalPairs(new int[] {1, 1, 1, 1})).isEqualTo(6);
  }
}
