package MultiThreading;


public class MonitorExemplo {
        private int contador = 0;

        public synchronized void incrementar(String name){
            try{
                contador++;
            System.out.println("Contador incrementado para: " + contador + "por " + name);
            Thread.sleep(2000);
            } catch (InterruptedException e){
                System.out.println(e);
            }
            
        }
    
    public static void main (String[] args){

        MonitorExemplo monitor = new MonitorExemplo();

        Thread t1 = new Thread(new Tarefa(monitor), "Thread 1");
        Thread t2 = new Thread(new Tarefa(monitor), "Thread 2");

        t1.start();
        t2.start();
    }

    static class Tarefa implements Runnable{
        private MonitorExemplo monitor;

        public Tarefa(MonitorExemplo monitor){
            this.monitor = monitor;
        }

        @Override
        public void run(){
                monitor.incrementar(Thread.currentThread().getName());
                
        }
    }
}
