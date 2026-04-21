package co.edu.uniquindio.poo;
import co.edu.uniquindio.poo.model.*;

import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.logging.Logger;
import org.junit.jupiter.api.Test;

public class SalarioNetoPositivoTest {
    private static final Logger LOG = Logger.getLogger(SalarioNetoPositivoTest.class.getName());

    @Test
    void salarioNetoDebeSerPositivo() {
        Empleado emp = new EmpleadoVenta(
                "Juan", "123", 30,
                1000, CategoriaEmpleado.JUNIOR,
                0.04f, 0.04f, 5000, 0.1f);

        ResumenPago resumen = emp.generarResumenPago();

        assertTrue(resumen.salarioNeto() > 0, "El salario neto debe ser positivo");
    }
}
