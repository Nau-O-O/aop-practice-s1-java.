package homework.h16;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  @Test
  void findsJudgeInTwoPersonTown() {
    assertThat(new T2().findJudge(2, new int[][] {{1, 2}})).isEqualTo(2);
  }

  @Test
  void findsPersonTrustedByEveryoneElse() {
    assertThat(new T2().findJudge(3, new int[][] {{1, 3}, {2, 3}})).isEqualTo(3);
  }

  @Test
  void rejectsCandidateWhoTrustsAnotherPerson() {
    assertThat(new T2().findJudge(3, new int[][] {{1, 3}, {2, 3}, {3, 1}})).isEqualTo(-1);
  }

  @Test
  void findsOnlyResidentWithoutTrust() {
    assertThat(new T2().findJudge(1, new int[0][0])).isOne();
  }
}
