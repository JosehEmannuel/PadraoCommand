package command;

public class Main {

    public static void main(String[] args) {

        Drone drone = new Drone("DR-01");

        Comando decolar = new DecolarCommand(drone);
        Comando entregar = new EntregarPacoteCommand(drone);
        Comando retornar = new RetornarBaseCommand(drone);
        Comando pousar = new PousarCommand(drone);

        CentralControle central = new CentralControle();

        System.out.println("=== CENTRAL DE CONTROLE DE DRONES ===\n");

        central.executarComando(decolar, "Decolagem autorizada");
        central.executarComando(entregar, "Entrega de pacote iniciada");
        central.executarComando(retornar, "Retorno para base");
        central.executarComando(pousar, "Pouso autorizado");

        central.exibirHistorico();
    }
}