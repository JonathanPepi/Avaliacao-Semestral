package Questao_5;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Iniciando Sistema Multi-Thread ---");

        Thread t1 = new Thread(() -> {
            Logger logger1 = Logger.getInstance();
            logger1.log("INFO", "Thread 1 registrando evento.");
        });

        Thread t2 = new Thread(() -> {
            Logger logger2 = Logger.getInstance();
            logger2.log("ERROR", "Thread 2 registrando falha.");
        });

        Thread t3 = new Thread(() -> {
            Logger logger3 = Logger.getInstance();
            logger3.log("AUDIT", "Thread 3 registrando acesso.");
        });

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n--- Verificação de Identidade ---");
        Logger refA = Logger.getInstance();
        Logger refB = Logger.getInstance();

        if (refA == refB) {
            System.out.println("Sucesso: refA e refB apontam para o mesmo objeto na memória.");
        } else {
            System.out.println("Falha: Singleton violado!");
        }
    }
}