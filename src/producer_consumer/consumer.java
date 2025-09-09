package producer_consumer;

public class consumer extends Thread{
    customer c;
    consumer(customer c) {
        this.c = c;
    }
    public void run(){
        while(true){
            c.consume_item();
            try{Thread.sleep(2000);}catch (Exception e){e.getStackTrace();}
        }

    }
}
