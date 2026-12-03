package homework.h14;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  @Test
  void removesPairsThatBecomeAdjacent() {
    assertThat(new T1().removeDuplicates("abbaca")).isEqualTo("ca");
  }

  @Test
  void removesNestedPairs() {
    assertThat(new T1().removeDuplicates("azxxzy")).isEqualTo("ay");
  }

  @Test
  void keepsSingleLetter() {
    assertThat(new T1().removeDuplicates("a")).isEqualTo("a");
  }

  @Test
  void canRemoveTheWholeString() {
    assertThat(new T1().removeDuplicates("abba")).isEmpty();
  }
}
