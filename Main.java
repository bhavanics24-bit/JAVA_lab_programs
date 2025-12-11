class BMS extends Thread{
    public void run(){
        try{
            while(true){
                System.out.println("BMS COLLEGE OF ENGINEERING");
                Thread.sleep(10000);
            }
        }
        catch(InterruptedException e){
            System.out.println("BMS THREAD INTERRUPTED");
        }
    }
}

class CSE extends Thread{
    public void run(){
        try{
            while(true){
                System.out.println("CSE");
                Thread.sleep(2000);
            }

        }
        catch(InterruptedException e){
            System.out.println("CSE THREAD INTERRUPTED");
        }   
    }
}

public class main{
    public static void main(String[] args){
        BMS t1=new BMS();
        CSE t2=new CSE();
        t1.start();
        t2.start();

        Thread.sleep(20000)
        t1.interrupt;
        t2.interrupt;
    }
    
}
