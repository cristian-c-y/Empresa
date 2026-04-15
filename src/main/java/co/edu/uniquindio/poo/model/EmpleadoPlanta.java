package co.edu.uniquindio.poo.model;
import lombok.Data;

@Data
public class EmpleadoPlanta extends Empleado {

    private String cargo;
    private int horasExtra;
    private int ValorHoraExtra;
    private int AuxilioTransporte;

    public EmpleadoPlanta(String nombre, String documento, int edad,
                          float salarioBase, CategoriaEmpleado categoria,
                          float descuentoSalud, float descuentoPension, String cargo,
                          int horasExtra, int valorHoraExtra, int auxilioTransporte) {

        super(nombre, documento, edad, salarioBase, categoria, descuentoSalud, descuentoPension);
        this.cargo = cargo;
        this.horasExtra = horasExtra;
        ValorHoraExtra = valorHoraExtra;
        AuxilioTransporte = auxilioTransporte;

        if (horasExtra < 0)
            throw new IllegalArgumentException("Las horas extra no pueden ser negativas");
        if (valorHoraExtra < 0)
            throw new IllegalArgumentException("El valor de la hora extra no puede ser negativo");
    }


    @Override
    public float calcularSalarioBruto() {
        return salarioBase + (horasExtra * ValorHoraExtra) + AuxilioTransporte + bonificacionCategoria();
    }

    public ResumenPago generarResumenPago() {
        float salarioBruto = calcularSalarioBruto();
        float descuento = calcularDescuento();
        float salarioNeto = calcularSalarioNeto();
        return new ResumenPago(nombre, documento, categoria, salarioBruto, descuento, salarioNeto);
    }



    @Override
    public String toString() {
        return "EmpleadoPlanta " + '\n' +
                super.toString() + "\n" +
                "cargo= " + cargo + '\n' +
                "horasExtra= " + horasExtra + '\n' +
                "ValorHoraExtra= " + ValorHoraExtra + '\n' +
                "AuxilioTransporte= " + AuxilioTransporte + "\n";
    }
}
