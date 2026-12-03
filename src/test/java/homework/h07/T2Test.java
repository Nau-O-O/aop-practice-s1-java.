package homework.h07;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  private final T2 sol = new T2();

  @Test
  void countsOddAndEvenSteps() {
    assertThat(sol.numberOfSteps(14)).isEqualTo(6);
  }

  @Test
  void usesNoStepsForZero() {
    assertThat(sol.numberOfSteps(0)).isZero();
  }

  @Test
  void countsStepsForEight() {
    assertThat(sol.numberOfSteps(8)).isEqualTo(4);
  }
}
