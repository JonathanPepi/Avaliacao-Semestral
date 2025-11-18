package Questao_5;

public class Logger {
    private static volatile Logger instance;

    private Logger() {
        System.out.println(">> Inicializando o Logger...");
    }

    public static Logger getInstance() {
        if (instance == null) {

            synchronized (Logger.class) {

                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public void log(String tipo, String mensagem) {
        System.out.println("[LOG - " + tipo + "] " + mensagem + " (Instância: " + this.hashCode() + ")");
    }
}