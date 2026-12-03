package homework.h07;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 sol = new T1();

  @Test
  void substitutesFizzAndBuzz() {
    assertThat(sol.fizzBuzz(5)).containsExactly("1", "2", "Fizz", "4", "Buzz");
  }

  @Test
  void substitutesFizzBuzzForFifteen() {
    assertThat(sol.fizzBuzz(15)).hasSize(15).endsWith("FizzBuzz");
  }

  @Test
  void producesFizzAtThree() {
    assertThat(sol.fizzBuzz(3)).containsExactly("1", "2", "Fizz");
  }
}
