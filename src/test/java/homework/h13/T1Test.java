package homework.h13;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  @Test
  void findsFirstBadVersionAfterGoodVersions() {
    assertThat(new T1(version -> version >= 4).firstBadVersion(5)).isEqualTo(4);
  }

  @Test
  void findsOnlyVersion() {
    assertThat(new T1(version -> true).firstBadVersion(1)).isOne();
  }

  @Test
  void handlesLastVersionWithoutOverflow() {
    assertThat(new T1(version -> version == Integer.MAX_VALUE).firstBadVersion(Integer.MAX_VALUE))
        .isEqualTo(Integer.MAX_VALUE);
  }
}
