package co.edu.uniquindio.poo;
import co.edu.uniquindio.poo.model.*;

import org.junit.jupiter.api.Test;
import java.util.logging.Logger;
import static org.junit.jupiter.api.Assertions.assertNull;

public class EmpleadoPorDoucmentoTest {
    private static final Logger LOG = Logger.getLogger(EmpleadoPorDoucmentoTest.class.getName());

     @Test
    void buscarPorDocumentoInexistenteRetorneNull() {
        Empresa empresa = new Empresa("hi");
        Empleado empleado = new EmpleadoVenta(
                "Juan ", "123", 34,
                1000, CategoriaEmpleado.JUNIOR,
                0.04f, 0.04f, 5000, 0.1f);

         empresa.registrarEmpleado(empleado);

         Empleado resultado = empresa.buscarPorDocumento("987654321");
         assertNull(resultado);

    }
}
