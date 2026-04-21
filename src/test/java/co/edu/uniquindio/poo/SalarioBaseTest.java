package co.edu.uniquindio.poo;
import co.edu.uniquindio.poo.model.*;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class SalarioBaseTest {

    @Test
    void verificarSalarioBaseLanceExepcionSIEsNegativo() {

        assertThrows(IllegalArgumentException.class, () -> {
                new EmpleadoVenta(
                "Juan", "123", 30,
                -1000, CategoriaEmpleado.JUNIOR,
                0.04f, 0.04f, 5000, 0.1f);

        });
    }
}
