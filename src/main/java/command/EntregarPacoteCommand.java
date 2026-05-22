package command;

public class EntregarPacoteCommand implements Comando {

    private final Drone drone;

    public EntregarPacoteCommand(Drone drone) {
        this.drone = drone;
    }

    @Override
    public void executar() {
        drone.entregarPacote();
    }
}