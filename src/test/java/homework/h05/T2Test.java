package homework.h05;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 sol = new T2();

  @Test
  void squaresMixedSignsInSortedOrder() {
    assertThat(sol.sortedSquares(new int[] {-4, -1, 0, 3, 10})).containsExactly(0, 1, 9, 16, 100);
  }

  @Test
  void keepsDuplicateSquares() {
    assertThat(sol.sortedSquares(new int[] {-7, -3, 2, 3, 11})).containsExactly(4, 9, 9, 49, 121);
  }

  @Test
  void squaresLargestMagnitude() {
    assertThat(sol.sortedSquares(new int[] {-10000})).containsExactly(100000000);
  }
}
