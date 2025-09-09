package producer_consumer;

public class producer extends Thread {
    customer c;
    producer(customer c) {
        this.c = c;
    }

    public void run() {
        int i = 1;
            while (true) {
                c.produce_item(i);
                try{Thread.sleep(1000);}catch (Exception e){e.getStackTrace();}
                 i++;
            }
        }

}