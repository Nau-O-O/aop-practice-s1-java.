package homework.h16;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  @Test
  void recolorsOnlyOrthogonallyConnectedPixels() {
    int[][] image = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
    assertThat(new T1().floodFill(image, 1, 1, 2))
        .isDeepEqualTo(new int[][] {{2, 2, 2}, {2, 2, 0}, {2, 0, 1}});
  }

  @Test
  void keepsImageWhenColorAlreadyMatches() {
    int[][] image = {{0, 0, 0}, {0, 0, 0}};
    assertThat(new T1().floodFill(image, 0, 0, 0))
        .isDeepEqualTo(new int[][] {{0, 0, 0}, {0, 0, 0}});
  }

  @Test
  void recolorsSinglePixel() {
    assertThat(new T1().floodFill(new int[][] {{0}}, 0, 0, 65535))
        .isDeepEqualTo(new int[][] {{65535}});
  }
}
