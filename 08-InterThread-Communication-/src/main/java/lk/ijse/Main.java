package lk.ijse;

public class Main {
    public static void main(String[] args) {
        A a = new A();

        Thread producerThread = new Thread(new Producer(a));
        Thread consumerThread = new Thread(new Consumer(a));

        producerThread.start();
        consumerThread.start();
    }
}

class A {
    private int num;
    private boolean flag = false;

    synchronized void put(int num) {
        while (flag) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        this.num = num;

        flag = true;
        System.out.println("Put: " + num);
        notify();
    }

    synchronized void get() {
        while (!flag) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Get: " + num);

        flag = false;
        notify();
    }
}

class Consumer implements Runnable {
    A a;

    Consumer(A a) {
        this.a = a;
    }

    @Override
    public void run() {
        while (true) {
            a.get();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class Producer implements Runnable {
    A a;

    Producer(A a) {
        this.a = a;
    }

    @Override
    public void run() {
        int i = 0;
        while (true) {
            a.put(i++);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}