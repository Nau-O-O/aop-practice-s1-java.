package homework.h08;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 sol = new T2();

  @Test
  void countsPairsWithRepeatedValues() {
    assertThat(sol.countPairs(List.of(-1, 1, 2, 3, 1), 2)).isEqualTo(3);
  }

  @Test
  void excludesPairEqualToTarget() {
    assertThat(sol.countPairs(List.of(1, 2), 3)).isZero();
  }

  @Test
  void preservesInputOrder() {
    List<Integer> input = new ArrayList<>(List.of(2, 1));
    assertThat(sol.countPairs(input, 4)).isOne();
    assertThat(input).containsExactly(2, 1);
  }

  @Test
  void findsNoPairsWithOneElement() {
    assertThat(sol.countPairs(List.of(1), 50)).isZero();
  }

  @Test
  void countsNegativePairs() {
    assertThat(sol.countPairs(List.of(-6, 2, 5, -2, -7, -1, 3), -2)).isEqualTo(10);
  }
}
