package homework.h12;

// advanced
// https://leetcode.com/problems/relative-sort-array/
public class T2 {
    public int numberOfSteps(int num) {
        int steps = 0;

        while (num > 0) {
            if (num % 2 == 0) {
                num /= 2;
            } else {
                num--;
            }
            steps++;
        }

        return steps;
    }
}