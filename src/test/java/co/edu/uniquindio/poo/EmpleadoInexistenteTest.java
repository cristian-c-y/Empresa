package co.edu.uniquindio.poo;
import co.edu.uniquindio.poo.model.*;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import java.util.logging.Logger;

public class EmpleadoInexistenteTest {
    private static final Logger LOG = Logger.getLogger(EmpleadoInexistenteTest.class.getName());

    @Test
    void empleadoInexistenteRetorneNull() {
        Empresa empresa = new Empresa("hi");
        Empleado empleado = new EmpleadoVenta(
                "Juan ", "123", 34,
                1000, CategoriaEmpleado.JUNIOR,
                0.04f, 0.04f, 5000, 0.1f);

         empresa.registrarEmpleado(empleado);

         Optional <Empleado> empleadoInexistente = empresa.buscarEmpleado("987654321");

        assertTrue(empleadoInexistente.isEmpty());
    }

}
