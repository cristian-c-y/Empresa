package co.edu.uniquindio.poo;
import co.edu.uniquindio.poo.model.*;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SalarioNetoMayorSalarioBaseTest {

    @Test
    void verificarSalarioNetoMayorSalarioBase() {
            EmpleadoVenta empleadoPlanta = new EmpleadoVenta(
                    "Juan ", "789", 30,
                    1000, CategoriaEmpleado.JUNIOR,
                    0.04f, 0.04f,
                    5000, 0.1f);
            double salarioNeto = empleadoPlanta.calcularSalarioNeto();

            assertTrue(salarioNeto > empleadoPlanta.getSalarioBase(), "El salario neto debe ser mayor que el salario base");
    }
}
