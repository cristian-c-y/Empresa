package co.edu.uniquindio.poo;
import co.edu.uniquindio.poo.model.*;

import org.junit.jupiter.api.Test;

public class CalcularSalarioNetoEmpleadoTemporalTest {

    @Test
    void SalarioNetoDebeSerMayorACero() {
        EmpleadoTemporal empleadoTemporal = new EmpleadoTemporal(
                "Maria Gomez", "987654321", 25,
                800, CategoriaEmpleado.SEMISENIOR,
                0.03f, 0.03f,
                20, 50);

        double salarioNeto = empleadoTemporal.calcularSalarioNeto();

        assert(salarioNeto > 0);
    }
}
