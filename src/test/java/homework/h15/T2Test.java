package homework.h15;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  @Test
  void includesBothRangeEndpoints() {
    T2.TreeNode tree =
        new T2.TreeNode(
            10,
            new T2.TreeNode(5, new T2.TreeNode(3), new T2.TreeNode(7)),
            new T2.TreeNode(15, null, new T2.TreeNode(18)));
    assertThat(new T2().rangeSumBST(tree, 7, 15)).isEqualTo(32);
  }

  @Test
  void sumsMatchingNodesAcrossSubtrees() {
    T2.TreeNode tree =
        new T2.TreeNode(
            10,
            new T2.TreeNode(
                5,
                new T2.TreeNode(3, new T2.TreeNode(1), null),
                new T2.TreeNode(7, new T2.TreeNode(6), null)),
            new T2.TreeNode(15, new T2.TreeNode(13), new T2.TreeNode(18)));
    assertThat(new T2().rangeSumBST(tree, 6, 10)).isEqualTo(23);
  }

  @Test
  void returnsZeroWhenSingleNodeIsOutsideRange() {
    assertThat(new T2().rangeSumBST(new T2.TreeNode(1), 2, 3)).isZero();
  }
}
