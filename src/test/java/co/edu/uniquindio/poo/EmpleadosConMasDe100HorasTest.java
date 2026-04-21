package co.edu.uniquindio.poo;
import co.edu.uniquindio.poo.model.*;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.logging.Logger;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmpleadosConMasDe100HorasTest {
private static final Logger LOG = Logger.getLogger(EmpleadosConMasDe100HorasTest.class.getName());
    @Test
    void RetornarEmpleadosConMasDe100Horas() {
        Empresa empresa = new Empresa("Empresa XYZ");

        EmpleadoTemporal empleado1 = new EmpleadoTemporal(
                "Empleado 1", "111", 30,
                800, CategoriaEmpleado.SEMISENIOR,
                0.03f, 0.03f,
                120, 50);

        EmpleadoTemporal empleado2 = new EmpleadoTemporal(
                "Empleado 2", "222", 28,
                750, CategoriaEmpleado.JUNIOR,
                0.02f, 0.02f,
                80, 50);

        EmpleadoTemporal empleado3 = new EmpleadoTemporal(
                "Empleado 3", "333", 35,
                900, CategoriaEmpleado.SENIOR,
                0.05f, 0.05f,
                150, 50);

        empresa.registrarEmpleado(empleado1);
        empresa.registrarEmpleado(empleado2);
        empresa.registrarEmpleado(empleado3);

        List<Empleado> empleadosConMasDe100Horas = empresa.empleadoTemporaleMasDe100Horas();

        assertEquals(2, empleadosConMasDe100Horas.size());
        assertEquals("Empleado 1", empleadosConMasDe100Horas.get(0).getNombre());
        assertEquals("Empleado 3", empleadosConMasDe100Horas.get(1).getNombre());
    }
}
