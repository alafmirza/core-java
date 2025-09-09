package Syncronization;

public  class bank implements Runnable{
     static int balance =5000;
     static int withdraw;

    public  bank(int withdraw){
        this.withdraw=withdraw;
    }
     public  synchronized  void run(){
       String name = Thread.currentThread().getName();
        if(withdraw<=balance){
            System.out.println(name+" recive money");
            balance=balance-withdraw;
        }
        else
        {
            System.out.println("insufficent balance");
        }

    }
}
   class customer{
           public static void main(String[] args) {
               bank bnk1 = new bank(5000);                          // 1 lock
               Thread t1 = new Thread(bnk1); t1.setName("rahul");
               Thread t2 = new Thread(bnk1);t2.setName("raj");

               bank bnk2 = new bank(5000);                             //1 lock
               Thread t3 = new Thread(bnk2);t3.setName("karan");
               Thread t4 = new Thread(bnk2);t4.setName("shyam");
               t1.start();
               t2.start();
               t3.start();
               t4.start();
           }
       }


