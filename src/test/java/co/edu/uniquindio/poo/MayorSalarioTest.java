package co.edu.uniquindio.poo;
import co.edu.uniquindio.poo.model.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.logging.Logger;

public class MayorSalarioTest {
    private static final Logger LOG = Logger.getLogger(MayorSalarioTest.class.getName());
    @Test
    void empleadoConMayorSalario(){

        Empresa empresa = new Empresa("polution");

         Empleado emp1 = new EmpleadoVenta(
                "Juan ", "123", 30,
                1000, CategoriaEmpleado.JUNIOR,
                0.04f, 0.04f,
                5000, 0.1f);

        Empleado emp2 = (new EmpleadoVenta(
                "Ana Gomez", "987654321", 28,
                1200, CategoriaEmpleado.SENIOR,
                0.05f, 0.05f,
                7000, 0.15f));

        Empleado emp3 = (new  EmpleadoVenta(
                "Carlos Lopez", "456789123", 35,
                1100, CategoriaEmpleado.SEMISENIOR,
                0.03f, 0.03f,
                6000, 0.1f));

        empresa.registrarEmpleado(emp1);
        empresa.registrarEmpleado(emp2);
        empresa.registrarEmpleado(emp3);

        List<Empleado> resultado = empresa.empleadosConSalarioMayorA(1500);

        assertEquals(2, resultado.size());
        assertEquals("Ana Gomez", resultado.get(0).getNombre());
        assertEquals("Carlos Lopez", resultado.get(1).getNombre());

    }
}
