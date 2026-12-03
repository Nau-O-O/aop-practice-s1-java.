package homework.h16;

import java.util.ArrayDeque;
import java.util.Queue;

// https://leetcode.com/problems/flood-fill/
public class T1 {
  private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

  public int[][] floodFill(int[][] image, int sr, int sc, int color) {
    int original = image[sr][sc];
    if (original == color) {
      return image;
    }
    Queue<int[]> pending = new ArrayDeque<>();
    image[sr][sc] = color;
    pending.add(new int[] {sr, sc});
    while (!pending.isEmpty()) {
      int[] pixel = pending.remove();
      for (int[] direction : DIRECTIONS) {
        int row = pixel[0] + direction[0];
        int column = pixel[1] + direction[1];
        if (row >= 0
            && row < image.length
            && column >= 0
            && column < image[0].length
            && image[row][column] == original) {
          image[row][column] = color;
          pending.add(new int[] {row, column});
        }
      }
    }
    return image;
  }
}
