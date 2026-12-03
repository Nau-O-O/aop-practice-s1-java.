package homework.h15;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T1Test {
  @Test
  void invertsTwoLevels() {
    T1.TreeNode tree =
        new T1.TreeNode(
            4,
            new T1.TreeNode(2, new T1.TreeNode(1), new T1.TreeNode(3)),
            new T1.TreeNode(7, new T1.TreeNode(6), new T1.TreeNode(9)));
    T1.TreeNode inverted = new T1().invertTree(tree);
    assertThat(inverted).isSameAs(tree);
    assertThat(
            new int[] {
              inverted.val,
              inverted.left.val,
              inverted.right.val,
              inverted.left.left.val,
              inverted.left.right.val,
              inverted.right.left.val,
              inverted.right.right.val
            })
        .containsExactly(4, 7, 2, 9, 6, 3, 1);
  }

  @Test
  void swapsTwoLeaves() {
    T1.TreeNode inverted =
        new T1().invertTree(new T1.TreeNode(2, new T1.TreeNode(1), new T1.TreeNode(3)));
    assertThat(inverted.left.val).isEqualTo(3);
    assertThat(inverted.right.val).isEqualTo(1);
  }

  @Test
  void keepsEmptyTree() {
    assertThat(new T1().invertTree(null)).isNull();
  }

  @Test
  void movesOnlyChildToOtherSide() {
    T1.TreeNode inverted = new T1().invertTree(new T1.TreeNode(2, new T1.TreeNode(1), null));
    assertThat(inverted.left).isNull();
    assertThat(inverted.right.val).isOne();
  }
}
