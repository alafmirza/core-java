package Syncronization;

public class interThread implements Runnable{

    int n = 0;
        public  synchronized void run() {                   // thread-0
            for (int i=1;i<=10;i++){
                n=n+100;
            }
                Thread.currentThread().notify();
    }

    public static void main(String[] args) throws Exception {   //main thread
        interThread th1 = new interThread();
        Thread t1 = new Thread(th1);
        t1.start();
        synchronized (t1) {
            t1.wait();
            System.out.println(th1.n);
        }
    }

}
