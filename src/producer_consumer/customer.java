package producer_consumer;

public class customer {
    boolean bol= false;
    int n;
    public synchronized void produce_item(int n){
      if(bol==true){
          try{wait();}catch (Exception e){e.getStackTrace();}
      }
        this.n=n;
        System.out.println("produce "+this.n);
       bol=true;
       notify();
    }
    public synchronized void consume_item(){
   if(bol==false){
       try{wait();}catch (Exception e){e.getStackTrace();}

   }
        System.out.println("consume "+this.n);
    bol=false;
   notify();
    }

}
