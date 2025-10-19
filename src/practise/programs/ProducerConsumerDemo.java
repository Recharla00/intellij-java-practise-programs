package practise.programs;

import java.util.LinkedList;
import java.util.Queue;

class SharedBuffer {

        private final Queue<Integer> queue = new LinkedList<>();
        private final int CAPACITY = 5;

        public synchronized void produce(int value) throws InterruptedException {

            while (queue.size() == CAPACITY) {
                wait(); // wait if buffer is full
            }
            queue.add(value);
            System.out.println("Produced: " + value);
            notifyAll(); // notify consumer
        }

        public synchronized int consume() throws InterruptedException {
            while (queue.isEmpty()) {
                wait(); // wait if buffer is empty
            }
            int val = queue.poll();
            System.out.println("Consumed: " + val);
            notifyAll(); // notify producer
            return val;
        }
    }

    public class ProducerConsumerDemo {
        public static void main(String[] args) {
            SharedBuffer buffer = new SharedBuffer();

            // Producer Thread
            Thread producer = new Thread(() -> {
                for (int i = 1; i <= 10; i++) {
                    try { buffer.produce(i); Thread.sleep(200); } catch (Exception e) {}
                }
            });

            // Consumer Thread
            Thread consumer = new Thread(() -> {
                for (int i = 1; i <= 10; i++) {
                    try { buffer.consume(); Thread.sleep(500); } catch (Exception e) {}
                }
            });

            producer.start();
            consumer.start();
        }
    }