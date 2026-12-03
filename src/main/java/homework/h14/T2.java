package homework.h14;

import java.util.Stack;

// https://leetcode.com/problems/implement-queue-using-stacks/
public class T2 {
  private final Stack<Integer> incoming = new Stack<>();
  private final Stack<Integer> outgoing = new Stack<>();

  public void push(int value) {
    incoming.push(value);
  }

  public int pop() {
    moveToOutgoingIfNeeded();
    return outgoing.pop();
  }

  public int peek() {
    moveToOutgoingIfNeeded();
    return outgoing.peek();
  }

  public boolean empty() {
    return incoming.isEmpty() && outgoing.isEmpty();
  }

  private void moveToOutgoingIfNeeded() {
    if (outgoing.isEmpty()) {
      while (!incoming.isEmpty()) {
        outgoing.push(incoming.pop());
      }
    }
  }
}
