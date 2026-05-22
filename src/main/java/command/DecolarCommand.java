package command;

public class DecolarCommand implements Comando {

    private final Drone drone;

    public DecolarCommand(Drone drone) {
        this.drone = drone;
    }

    @Override
    public void executar() {
        drone.decolar();
    }
}