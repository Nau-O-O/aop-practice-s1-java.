package homework.h01;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 sol = new T2();

  @Test
  void countsOddEndpoints() {
    assertThat(sol.countOdds(3, 7)).isEqualTo(3);
  }

  @Test
  void handlesEvenSingleton() {
    assertThat(sol.countOdds(8, 8)).isZero();
  }

  @Test
  void countsAtMaximumEndpoint() {
    assertThat(sol.countOdds(999999999, 1000000000)).isOne();
  }
}
