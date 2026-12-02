package homework.h08;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 sol = new T2();

  @Test
  void countsPairsWithRepeatedValues() {
    assertThat(sol.countPairs(new java.util.ArrayList<>(java.util.List.of(-1, 1, 2, 3, 1)), 2))
        .isEqualTo(3);
  }

  @Test
  void excludesPairEqualToTarget() {
    assertThat(sol.countPairs(new java.util.ArrayList<>(java.util.List.of(1, 2)), 3)).isZero();
  }
}
