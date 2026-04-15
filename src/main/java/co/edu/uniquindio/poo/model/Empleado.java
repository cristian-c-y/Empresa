package co.edu.uniquindio.poo.model;
import lombok.Data;

@Data

public abstract class Empleado {

    protected String nombre;
    protected String documento;
    protected int edad;
    protected float salarioBase;
    protected CategoriaEmpleado categoria;
    protected float descuentoSalud;
    protected float descuentoPension;

    public Empleado(String nombre, String documento, int edad, float salarioBase,
                    CategoriaEmpleado categoria, float descuentoSalud, float descuentoPension) {
        this.nombre = nombre;
        this.documento = documento;
        this.edad = edad;
        this.salarioBase = salarioBase;
        this.categoria = categoria;
        this.descuentoSalud = descuentoSalud;
        this.descuentoPension = descuentoPension;

        if (salarioBase < 0)
            throw new IllegalArgumentException("El salario base no puede ser negativo");
        if (descuentoSalud < 0 || descuentoSalud > 1)
            throw new IllegalArgumentException("El descuento de salud debe estar entre 0 y 1");
        if (descuentoPension < 0 || descuentoPension > 1)
            throw new IllegalArgumentException("El descuento de pensión debe estar entre 0 y 1");
    }


    public abstract float calcularSalarioBruto();


    public float calcularDescuento() {
        return salarioBase * descuentoPension + salarioBase * descuentoSalud;
    }

    public float calcularSalarioNeto() {
        float descuento= calcularDescuento();
        return calcularSalarioBruto() - descuento;
    }

    public float bonificacionCategoria(){
        return salarioBase * categoria.getPorcentajeBonificacion();
    }

    public abstract ResumenPago generarResumenPago();

    @Override
    public String toString() {
        return "Nombre = " + nombre + "\n" +
                "documento= " + documento + '\n' +
                "edad= " + edad + '\n' +
                "salarioBase= " + salarioBase + '\n' +
                "categoria= " + categoria + '\n' +
                "descuentoSalud= " + descuentoSalud + '\n' +
                "descuentoPension= " + descuentoPension + "\n";
    }
}


