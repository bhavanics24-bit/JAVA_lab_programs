class SharedLock {
    boolean bmsDone = false;
}

class DisplayBMS extends Thread {
    SharedLock lock;

    DisplayBMS(SharedLock lock) {
        this.lock = lock;
    }

    public void run() {
        synchronized (lock) {
            try {
                for (int i = 0; i < 5; i++) {
                    System.out.println("BMS College of Engineering");
                    Thread.sleep(2000); 
                }
                lock.bmsDone = true;
                lock.notify();  // Wake up CSE thread
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class DisplayCSE extends Thread {
    SharedLock lock;

    DisplayCSE(SharedLock lock) {
        this.lock = lock;
    }

    public void run() {
        synchronized (lock) {
            try {
                while (!lock.bmsDone) {
                    lock.wait();
                }
                for (int i = 0; i < 5; i++) {
                    System.out.println("CSE");
                    Thread.sleep(2000);
                }

            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class MultiThreadDemo1 {
    public static void main(String[] args) {
        SharedLock lock = new SharedLock();

        DisplayBMS t1 = new DisplayBMS(lock);
        DisplayCSE t2 = new DisplayCSE(lock);

        t1.start();
        t2.start();
    }
}