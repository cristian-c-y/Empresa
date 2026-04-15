package co.edu.uniquindio.poo.model;
import lombok.Data;

@Data
public class EmpleadoTemporal extends Empleado {

    private int diasTrabajados;
    private float valorDia;

    public EmpleadoTemporal(String nombre, String documento, int edad,
                            float salarioBase, CategoriaEmpleado categoria,
                            float descuentoSalud, float descuentoPension,
                            int diasTrabajados, float valorDia) {

        super(nombre, documento, edad, salarioBase, categoria, descuentoSalud, descuentoPension);
        this.diasTrabajados = diasTrabajados;
        this.valorDia = valorDia;

        if (diasTrabajados < 0)
            throw new IllegalArgumentException("Los días trabajados no pueden ser negativos");

        if (valorDia < 0)
            throw new IllegalArgumentException("El valor del día no puede ser negativo");
    }

    @Override
    public float calcularSalarioBruto() {
        return (diasTrabajados * valorDia) + bonificacionCategoria();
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
                "EmpleadoTemporal " + '\n' +
                "diasTrabajados= " + diasTrabajados + '\n' +
                "valorDia= " + valorDia + "\n";
    }
}
