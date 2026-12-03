package homework.h12;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 sol = new T2();

  @Test
  void usesRelativeOrderThenSortsRemainingValues() {
    assertThat(
            sol.relativeSortArray(
                new int[] {2, 3, 1, 3, 2, 4, 6, 7, 9, 2, 19}, new int[] {2, 1, 4, 3, 9, 6}))
        .containsExactly(2, 2, 2, 1, 4, 3, 3, 9, 6, 7, 19);
  }

  @Test
  void preservesDuplicatesAndZero() {
    assertThat(sol.relativeSortArray(new int[] {0, 4, 4}, new int[] {4})).containsExactly(4, 4, 0);
  }

  @Test
  void handlesMaximumValueAndUnlistedDuplicates() {
    assertThat(sol.relativeSortArray(new int[] {1000, 2, 0, 1000}, new int[] {2}))
        .containsExactly(2, 0, 1000, 1000);
  }
}
