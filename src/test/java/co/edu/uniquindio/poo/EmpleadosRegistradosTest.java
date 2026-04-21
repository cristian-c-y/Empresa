package co.edu.uniquindio.poo;
import co.edu.uniquindio.poo.model.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.logging.Logger;

public class EmpleadosRegistradosTest {
    private static final Logger LOG = Logger.getLogger(EmpleadosRegistradosTest.class.getName());

    @Test
    public void VerificarEmpleadosRegistrados() {

            EmpleadoVenta empleadoVenta = new EmpleadoVenta(
                    "Juan", "123", 30,
                    1000, CategoriaEmpleado.JUNIOR,
                    0.04f, 0.04f,
                    5000, 0.1f);

            EmpleadoTemporal empleadoTemporal = new EmpleadoTemporal(
                    "Maria Gomez", "987654321", 25,
                    800, CategoriaEmpleado.SEMISENIOR,
                    0.03f, 0.03f,
                    20, 50);

            Empresa empresa = new Empresa("hi");
            empresa.registrarEmpleado(empleadoVenta);
            empresa.registrarEmpleado(empleadoTemporal);

            List<Empleado> Lista = empresa.getListaEmpleados();

            assertEquals( 2, Lista.size());
            assertEquals("Juan", Lista.get(0).getNombre());
            assertEquals("Maria Gomez", Lista.get(1).getNombre());
    }
}
