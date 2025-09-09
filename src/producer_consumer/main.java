package producer_consumer;

public class main {
    public static void main(String[] args) {
        customer cus= new customer();
        producer p= new producer(cus);
        consumer c= new consumer(cus);
        p.start();
        c.start();
    }
}
