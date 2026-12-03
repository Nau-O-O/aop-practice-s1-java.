package homework.h14;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class T2Test {
  @Test
  void peeksAndPopsInInsertionOrder() {
    T2 queue = new T2();
    queue.push(1);
    queue.push(2);
    assertThat(queue.peek()).isOne();
    assertThat(queue.pop()).isOne();
    assertThat(queue.empty()).isFalse();
  }

  @Test
  void keepsNewArrivalsBehindExistingItems() {
    T2 queue = new T2();
    assertThat(queue.empty()).isTrue();
    queue.push(1);
    queue.push(2);
    assertThat(queue.pop()).isOne();
    queue.push(3);
    assertThat(queue.pop()).isEqualTo(2);
    assertThat(queue.pop()).isEqualTo(3);
    assertThat(queue.empty()).isTrue();
  }
}
