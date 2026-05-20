package MultiThreading;

import java.util.concurrent.Semaphore;

public class Exemplo1 {
    static Semaphore semaforo = new Semaphore(1);
    public static void main(String[] args){

        Thread t1 = new Thread(new Tarefa(), "Thread 1");
        Thread t2 = new Thread(new Tarefa(), "Thread 2");

        t1.start();
        t2.start();
    }

    static class Tarefa implements Runnable{
        @Override
        public void run(){
            try{
                System.out.println(Thread.currentThread().getName() + "tentando acessar recurso...");
                semaforo.acquire();
                System.out.println(Thread.currentThread().getName() + "acessou recurso");


                Thread.sleep(2000);
                 System.out.println(Thread.currentThread().getName() + "liberando recurso");


                semaforo.release();

            } catch (InterruptedException e){
                System.out.println(e);
            }

        }
    }
}
