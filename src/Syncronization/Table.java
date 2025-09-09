package Syncronization;

public  class Table {
    public void printtable(int n) {
        synchronized (this) {
            for (int i = 1; i <= 10; i++) {
                System.out.println(n * i);
            }
        }
    }
}
 class thread1 implements Runnable{
    Table t;
    thread1(Table t){
        this.t=t;
    }
    public void run(){
        t.printtable(5);
    }

 }
 class thread2 implements Runnable{
    Table t;
    thread2(Table t){
        this.t=t;
    }
    public void run(){
        t.printtable(8);
    }
 }
class main{

    public static void main(String[] args) {
       Table obj = new Table();
       thread1 th1 = new thread1(obj);
       thread2 th2 = new thread2(obj);

       Thread t1 = new Thread(th1);
        Thread t2 = new Thread(th2);

        t1.start();
        t2.start();
    }
}
