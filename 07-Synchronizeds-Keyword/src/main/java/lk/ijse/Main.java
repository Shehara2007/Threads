package lk.ijse;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Calculator calculator = new Calculator();
        Thread t1 = new Thread(() -> {

            for (int i = 0; i < 1000; i++) {
                calculator.increment();
            }
        });
        Thread t2 = new Thread(() -> {

            for (int i = 0; i < 1000; i++) {
                calculator.increment();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(calculator.num);
    }
    static class Calculator {
        int num;
        public synchronized void increment() {
            num++;
        }
    }

    //race condition - unpredicatable result
    //data inconsistency - wrong result
    //deadlock - infinite loop

}