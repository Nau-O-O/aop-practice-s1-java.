package homework.h09;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 sol = new T2();

  @Test
  void checksEachChildAgainstMaximum() {
    assertThat(sol.kidsWithCandies(new int[] {2, 3, 5, 1, 3}, 3))
        .containsExactly(true, true, true, false, true);
  }

  @Test
  void acceptsTiesForMaximum() {
    assertThat(sol.kidsWithCandies(new int[] {1, 2, 3}, 1)).containsExactly(false, true, true);
  }

  @Test
  void findsOnlyOneChildAboveTheRest() {
    assertThat(sol.kidsWithCandies(new int[] {4, 2, 1, 1, 2}, 1))
        .containsExactly(true, false, false, false, false);
  }
}
