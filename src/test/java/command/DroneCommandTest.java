package command;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DroneCommandTest {

    @Test
    public void deveExecutarFluxoCompletoDeEntrega() {

        Drone drone = new Drone("DR-TESTE");

        Comando decolar = new DecolarCommand(drone);
        Comando entregar = new EntregarPacoteCommand(drone);
        Comando retornar = new RetornarBaseCommand(drone);
        Comando pousar = new PousarCommand(drone);

        decolar.executar();
        entregar.executar();
        retornar.executar();
        pousar.executar();

        Assertions.assertFalse(drone.isVoando());
    }

    @Test
    public void naoDevePermitirEntregaSemDecolagem() {

        Drone drone = new Drone("DR-ERRO");

        Comando entregar = new EntregarPacoteCommand(drone);

        entregar.executar();

        Assertions.assertFalse(drone.isVoando());
    }

    @Test
    public void naoDevePermitirPousarSemEstarVoando() {

        Drone drone = new Drone("DR-SOLO");

        Comando pousar = new PousarCommand(drone);

        pousar.executar();

        Assertions.assertFalse(drone.isVoando());
    }
}