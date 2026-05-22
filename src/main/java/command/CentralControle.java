package command;

import java.util.ArrayList;
import java.util.List;

public class CentralControle {

    private final List<String> historico = new ArrayList<>();

    public void executarComando(Comando comando, String descricao) {
        historico.add(descricao);
        comando.executar();
    }

    public void exibirHistorico() {
        System.out.println("\n=== HISTÓRICO DE COMANDOS ===");

        for (String item : historico) {
            System.out.println("- " + item);
        }
    }
}