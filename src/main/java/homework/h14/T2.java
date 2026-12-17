package homework.h14;

import java.util.Stack;

// base
// https://leetcode.com/problems/implement-queue-using-stacks/description/

public class T2 {

  private Stack<Integer> input = new Stack<>();
  private Stack<Integer> output = new Stack<>();

  public void push(int x) {
    input.push(x);
  }

  public int pop() {
    moveElements();
    return output.pop();
  }

  public int peek() {
    moveElements();
    return output.peek();
  }

  public boolean empty() {
    return input.isEmpty() && output.isEmpty();
  }

  private void moveElements() {

    if (output.isEmpty()) {

      while (!input.isEmpty()) {
        output.push(input.pop());
      }
    }
  }

  public static void main(String[] args) {

    T2 queue = new T2();

    queue.push(1);
    queue.push(2);

    System.out.println(queue.peek());
    System.out.println(queue.pop());
    System.out.println(queue.empty());
  }
}
