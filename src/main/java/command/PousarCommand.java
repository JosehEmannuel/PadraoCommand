package command;

public class PousarCommand implements Comando {

    private final Drone drone;

    public PousarCommand(Drone drone) {
        this.drone = drone;
    }

    @Override
    public void executar() {
        drone.pousar();
    }
}