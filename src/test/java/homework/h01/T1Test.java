package homework.h01;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 sol = new T1();

  @Test
  void doublesAnOddNumber() {
    assertThat(sol.smallestEvenMultiple(5)).isEqualTo(10);
  }

  @Test
  void keepsAnEvenNumber() {
    assertThat(sol.smallestEvenMultiple(6)).isEqualTo(6);
  }

  @Test
  void doublesLargestAllowedOddNumber() {
    assertThat(sol.smallestEvenMultiple(149)).isEqualTo(298);
  }
}
