package Syncronization;

public  class Bus implements Runnable {
    int available=1;
    int passenger;
    public Bus(int passenger){
        this.passenger=passenger;
}
        public synchronized   void run(){
      if(available>=passenger){
          System.out.println(Thread.currentThread().getName()+" "+"reserve the seat");
           available = available-passenger;
      }
          else{
          System.out.println("sorry seat is not available");
          }
      }

    public static void main(String[] args) {
        Bus b = new Bus(1);

        Thread t1 = new Thread(b);
        Thread t2 = new Thread(b);
        Thread t3 = new Thread(b);

        t1.setName("shyam");
        t2.setName("rahul");
        t3.setName("karan");


        t1.start();
        t2.start();
        t3.start();
    }
    }

