package homework.h10;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  private final T1 sol = new T1();

  @Test
  void findsCharacterAfterSeveralRounds() {
    assertThat(sol.kthCharacter(5)).isEqualTo('b');
  }

  @Test
  void startsWithA() {
    assertThat(sol.kthCharacter(1)).isEqualTo('a');
  }

  @Test
  void findsTenthCharacter() {
    assertThat(sol.kthCharacter(10)).isEqualTo('c');
  }
}
