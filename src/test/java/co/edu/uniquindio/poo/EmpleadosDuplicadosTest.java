package co.edu.uniquindio.poo;
import co.edu.uniquindio.poo.model.*;

import co.edu.uniquindio.poo.model.Empresa;
import org.junit.jupiter.api.Test;
import java.util.logging.Logger;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmpleadosDuplicadosTest {
    private static final Logger LOG = Logger.getLogger(EmpleadosDuplicadosTest.class.getName());
    @Test
    void NoIngresarEmpleadosDuplicados(){
        Empresa empresa = new Empresa("Tech Solutions");
        Empleado empleado1 = new EmpleadoVenta(
                "Juan Perez", "123456789", 30,
                1000, CategoriaEmpleado.JUNIOR,
                0.04f, 0.04f, 5000, 0.1f);

        Empleado empleado2 = new EmpleadoVenta(
                "Maria Gomez", "123456789", 28,
                1200, CategoriaEmpleado.SEMISENIOR,
                0.05f, 0.05f, 6000, 0.15f);

        empresa.registrarEmpleado(empleado1);
        empresa.registrarEmpleado(empleado2);

        assertEquals(1, empresa.getListaEmpleados().size());
    }

}
