package co.edu.uniquindio.poo;

import co.edu.uniquindio.poo.model.EmpleadoVenta;
import co.edu.uniquindio.poo.model.CategoriaEmpleado;
import org.junit.jupiter.api.Test;

import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalcularSalarioBrutoTest {
    private static final Logger LOG = Logger.getLogger(CalcularSalarioBrutoTest.class.getName());


    @Test
    public void calcularSalarioBrutoVentas() {

        EmpleadoVenta empleadoVenta = new EmpleadoVenta(
                "Juan ", "789", 30,
                1000, CategoriaEmpleado.JUNIOR,
                0.04f, 0.04f,
                5000, 0.1f);

        double resultado = empleadoVenta.calcularSalarioBruto();

       assertEquals(1550, empleadoVenta.calcularSalarioBruto(), 0.01);
    }
}
