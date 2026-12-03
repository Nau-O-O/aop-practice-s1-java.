package homework.h03;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 sol = new T2();

  @Test
  void subtractsDivisibleNumbers() {
    assertThat(sol.differenceOfSums(10, 3)).isEqualTo(19);
  }

  @Test
  void handlesAllNumbersDivisible() {
    assertThat(sol.differenceOfSums(5, 1)).isEqualTo(-15);
  }

  @Test
  void addsAllValuesWhenNoneAreDivisible() {
    assertThat(sol.differenceOfSums(5, 6)).isEqualTo(15);
  }
}
