package co.edu.uniquindio.poo;
import co.edu.uniquindio.poo.model.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import java.util.Optional;

public class EmpleadoConMayorSalario {

    @Test
    void empleadoConMayorSalario() {
        Empresa empresa = new Empresa("Tech Solutions");

        Empleado empleado1 = new EmpleadoVenta(
                "Juan ", "123", 30,
                1000, CategoriaEmpleado.JUNIOR,
                0.04f, 0.04f, 5000, 0.1f);

        Empleado empleado2 = new EmpleadoTemporal(
                "Maria Gomez", "987654321", 25,
                800, CategoriaEmpleado.SEMISENIOR,
                0.03f, 0.03f, 20, 50);

        Empleado empleado3 = new EmpleadoVenta(
                "Carlos Sanchez", "555555555", 40,
                1500, CategoriaEmpleado.SENIOR,
                0.05f, 0.05f, 10000, 0.15f);

        empresa.registrarEmpleado(empleado1);
        empresa.registrarEmpleado(empleado2);
        empresa.registrarEmpleado(empleado3);

        Optional<Empleado> empleadoMayorSalario = empresa.empleadoMejorSalarioNeto();

        assertNotNull(empleadoMayorSalario);
        assertEquals("Carlos Sanchez", empleadoMayorSalario.get().getNombre());
    }
}
