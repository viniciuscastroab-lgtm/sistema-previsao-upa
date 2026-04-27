import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        GerenciadorAtendimento gerenciador = new GerenciadorAtendimento();

        System.out.println("--- SISTEMA UPA INTELIGENTE ---");
        
        System.out.print("Nome do paciente: ");
        String nome = teclado.nextLine();
        
        System.out.print("Cor da pulseira (Laranja, Amarelo, Verde, Azul): ");
        String cor = teclado.nextLine();
        
        System.out.print("Pessoas na frente (ou -1 se nao souber): ");
        int totalFila;

        try {
            totalFila = teclado.nextInt();
            teclado.nextLine(); // Limpa o buffer do teclado
            
            if (totalFila < 0) {
                System.out.println("(!) Calculando estimativa por horario...");
                totalFila = gerenciador.estimarFilaPorHorario();
            }
        } catch (Exception e) {
            System.out.println("(!) Entrada invalida. Usando estimativa automatica...");
            totalFila = gerenciador.estimarFilaPorHorario();
            teclado.nextLine(); // Limpa o erro do teclado
        }

        int tempoFinal = gerenciador.calcularPrevisao(cor, totalFila);

        System.out.println("\n========================================");
        System.out.println("PACIENTE: " + nome.toUpperCase());
        System.out.println("FILA CONSIDERADA: " + totalFila + " pessoas");
        System.out.println("TEMPO ESTIMADO: " + tempoFinal + " minutos");
        System.out.println("========================================");

        teclado.close();
    }
}