package homework.h12;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 sol = new T1();

  @Test
  void countsPositionsDifferentFromSortedOrder() {
    assertThat(sol.heightChecker(new int[] {1, 1, 4, 2, 1, 3})).isEqualTo(3);
  }

  @Test
  void handlesAlreadySortedHeights() {
    assertThat(sol.heightChecker(new int[] {1, 2, 2, 3})).isZero();
  }

  @Test
  void countsAllPositionsWhenTheyAllChange() {
    assertThat(sol.heightChecker(new int[] {5, 1, 2, 3, 4})).isEqualTo(5);
  }
}
