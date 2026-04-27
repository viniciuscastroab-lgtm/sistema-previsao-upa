import java.time.LocalTime;

public class GerenciadorAtendimento {

    // Estima a lotação da UPA baseada na hora do sistema
    public int estimarFilaPorHorario() {
        int horaAtual = LocalTime.now().getHour();
        
        // Horário de pico: 10h às 20h (10 pessoas na frente)
        if (horaAtual >= 10 && horaAtual <= 20) {
            return 10;
        } 
        // Madrugada: 00h às 05h (2 pessoas na frente)
        else if (horaAtual >= 0 && horaAtual <= 5) {
            return 2;
        }
        // Outros horários (5 pessoas na frente)
        else {
            return 5;
        }
    }

    public int calcularPrevisao(String cor, int pessoas) {
        int tempoBase;
        
        // .trim() remove espaços extras e .toLowerCase() ignora maiúsculas
        switch (cor.toLowerCase().trim()) {
            case "laranja": tempoBase = 15; break;
            case "amarelo": tempoBase = 30; break;
            case "verde":   tempoBase = 60; break;
            case "azul":    tempoBase = 120; break;
            default:        tempoBase = 10; // Caso a cor não seja reconhecida
        }

        // Cálculo: tempo da cor x (pessoas na frente + o próprio paciente)
        return tempoBase * (pessoas + 1);
    }
}