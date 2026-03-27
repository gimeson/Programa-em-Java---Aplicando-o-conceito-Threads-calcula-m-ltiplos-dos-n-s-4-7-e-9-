// Classe que representa uma tarefa executada em paralelo
class MultiplosTask implements Runnable {

    private int numero;

    // Construtor recebe o número base
    public MultiplosTask(int numero) {
        this.numero = numero;
    }

    @Override
    public void run() {

        System.out.println("Iniciando cálculo dos múltiplos de " + numero);

        for (int i = 1; i <= 20; i++) {
            int multiplo = numero * i;

            System.out.println(
                "Thread " + Thread.currentThread().getName()
                + " -> " + numero + " x " + i + " = " + multiplo
            );

            // Pequena pausa para visualizar o paralelismo
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Finalizado múltiplos de " + numero + "\n");
    }
}

public class ProcessamentoParalelo {

    public static void main(String[] args) {

        // Criando tarefas
        MultiplosTask tarefa4 = new MultiplosTask(4);
        MultiplosTask tarefa7 = new MultiplosTask(7);
        MultiplosTask tarefa9 = new MultiplosTask(9);

        // Criando threads
        Thread t1 = new Thread(tarefa4, "T-4");
        Thread t2 = new Thread(tarefa7, "T-7");
        Thread t3 = new Thread(tarefa9, "T-9");

        // Iniciando execução paralela
        t1.start();
        t2.start();
        t3.start();
    }
}