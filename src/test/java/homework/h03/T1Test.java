package homework.h03;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 sol = new T1();

  @Test
  void excludesExtremeSalaries() {
    assertThat(sol.average(new int[] {4000, 3000, 1000, 2000})).isEqualTo(2500.0);
  }

  @Test
  void keepsFractionalAverage() {
    assertThat(sol.average(new int[] {10, 3, 4, 5})).isEqualTo(4.5);
  }

  @Test
  void averagesTheOnlySalaryBetweenExtremes() {
    assertThat(sol.average(new int[] {2000, 1000, 3000})).isEqualTo(2000.0);
  }
}
