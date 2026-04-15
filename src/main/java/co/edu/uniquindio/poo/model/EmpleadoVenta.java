package co.edu.uniquindio.poo.model;
import lombok.Data;

@Data
public class EmpleadoVenta extends Empleado {

    private int totalVentas;
    private float porcentajeComision;

    public EmpleadoVenta(String nombre, String documento, int edad,
                          float salarioBase, CategoriaEmpleado categoria,
                          float descuentoSalud, float descuentoPension,
                          int totalVentas, float porcentajeComision) {

        super(nombre, documento, edad, salarioBase, categoria, descuentoSalud, descuentoPension);
        this.totalVentas = totalVentas;
        this.porcentajeComision = porcentajeComision;

        if (porcentajeComision < 0 || porcentajeComision > 1)
            throw new IllegalArgumentException("El porcentaje de comisión debe estar entre 0 y 1");
    }

    @Override
    public float calcularSalarioBruto() {
        return salarioBase + (totalVentas * porcentajeComision) + bonificacionCategoria();
    }

    public ResumenPago generarResumenPago() {
        float salarioBruto = calcularSalarioBruto();
        float descuento = calcularDescuento();
        float salarioNeto = calcularSalarioNeto();
        return new ResumenPago(nombre, documento, categoria, salarioBruto, descuento, salarioNeto);
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "EmpleadoVenta " + '\n' +
                "totalVentas= " + totalVentas + '\n' +
                "porcentajeComision= " + porcentajeComision + "\n";
    }
}
