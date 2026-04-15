package co.edu.uniquindio.poo.model;

public record ResumenPago( String nombre, String documento, CategoriaEmpleado categoria,
                           float salarioBruto, float descuento, float salarioNeto) {
}
