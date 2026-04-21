package co.edu.uniquindio.poo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import co.edu.uniquindio.poo.model.CategoriaEmpleado;
import co.edu.uniquindio.poo.model.EmpleadoTemporal;
import org.junit.jupiter.api.Test;
import java.util.logging.Logger;

public class EmpleadoTemporalTest {
    private static final Logger LOG = Logger.getLogger(EmpleadoTemporalTest.class.getName());

    @Test
    public void calcularSalarioBrutoTemporal() {

        EmpleadoTemporal empleadoTemporal = new EmpleadoTemporal(
                "Maria Gomez", "987654321", 25,
                800, CategoriaEmpleado.SEMISENIOR,
                0.03f, 0.03f,
                20, 50);

        assertNotEquals(0, empleadoTemporal.calcularSalarioBruto(), 0.01);
    }
}
