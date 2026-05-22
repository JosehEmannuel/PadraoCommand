package command;

public class Drone {

    private final String identificador;
    private boolean voando;

    public Drone(String identificador) {
        this.identificador = identificador;
        this.voando = false;
    }

    public void decolar() {
        if (voando) {
            System.out.println("Drone " + identificador + " já está voando.");
            return;
        }

        voando = true;
        System.out.println("Drone " + identificador + " decolando...");
    }

    public void pousar() {
        if (!voando) {
            System.out.println("Drone " + identificador + " já está no chão.");
            return;
        }

        voando = false;
        System.out.println("Drone " + identificador + " pousando...");
    }

    public void entregarPacote() {
        if (!voando) {
            System.out.println("Drone " + identificador + " não pode entregar pacote sem decolar.");
            return;
        }

        System.out.println("Drone " + identificador + " realizando entrega do pacote...");
    }

    public void retornarBase() {
        if (!voando) {
            System.out.println("Drone " + identificador + " não pode retornar sem estar voando.");
            return;
        }

        System.out.println("Drone " + identificador + " retornando para a base...");
    }

    public boolean isVoando() {
        return voando;
    }
}