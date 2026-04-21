package co.edu.uniquindio.poo;
import co.edu.uniquindio.poo.model.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.logging.Logger;

public class BonificacionTest {
    private static final Logger LOG = Logger.getLogger(BonificacionTest.class.getName());

    @Test
    void bonificacionJuniorMayorACero() {

        Empleado emp = new EmpleadoVenta(
                "Juan", "123", 30,
                1000, CategoriaEmpleado.JUNIOR,
                0.04f, 0.04f, 5000, 0.1f);

        double bonificacion = CategoriaEmpleado.JUNIOR.getPorcentajeBonificacion();

        assertTrue(bonificacion > 0, "La bonificación para la categoría JUNIOR debe ser mayor a cero");
    }
}
