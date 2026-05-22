package command;

public class RetornarBaseCommand implements Comando {

    private final Drone drone;

    public RetornarBaseCommand(Drone drone) {
        this.drone = drone;
    }

    @Override
    public void executar() {
        drone.retornarBase();
    }
}