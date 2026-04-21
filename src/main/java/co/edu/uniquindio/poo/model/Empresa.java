package co.edu.uniquindio.poo.model;
import java.util.*;
import lombok.Data;
import javax.swing.*;


@Data
public class Empresa {

    private String nombre;
    private List<Empleado> listaEmpleados;

    public Empresa(String nombre) {
        this.nombre = nombre;
        this.listaEmpleados = new ArrayList<>();
    }

    public boolean registrarEmpleado(Empleado empleado) {
        Optional <Empleado> existente = buscarEmpleado(empleado.getDocumento());

        if (existente.isPresent()) {
            return false;
        }
        listaEmpleados.add(empleado);
        return true;

    }

    public boolean registrarEmpleadoPlanta(String nombre, String documento, int edad,
                                           float salarioBase, CategoriaEmpleado categoria,
                                           float descuentoSalud, float descuentoPension, String cargo,
                                           int horasExtra, int valorHoraExtra, int auxilioTransporte) {

        EmpleadoPlanta nuevoEmpleado = new EmpleadoPlanta(
                nombre, documento, edad, salarioBase,
                categoria, descuentoSalud, descuentoPension,
                cargo, horasExtra, valorHoraExtra,
                auxilioTransporte);

        return registrarEmpleado(nuevoEmpleado);
    }

    public boolean registrarEmpleadoTemporal(String nombre, String documento, int edad,
                                           float salarioBase, CategoriaEmpleado categoria,
                                           float descuentoSalud, float descuentoPension,
                                           int diasTrabajados, float valorDia) {

        EmpleadoTemporal nuevoEmpleado = new EmpleadoTemporal(
                nombre, documento, edad, salarioBase,
                categoria, descuentoSalud, descuentoPension,
                diasTrabajados, valorDia);

        return registrarEmpleado(nuevoEmpleado);
    }

    public boolean registrarEmpleadoVenta(String nombre, String documento, int edad,
                                           float salarioBase, CategoriaEmpleado categoria,
                                           float descuentoSalud, float descuentoPension,
                                           int totalVentas, float porcentajeComision) {

        EmpleadoVenta nuevoEmpleado = new EmpleadoVenta(
                nombre, documento, edad, salarioBase,
                categoria, descuentoSalud, descuentoPension,
                totalVentas, porcentajeComision);

        return registrarEmpleado(nuevoEmpleado);
    }

    public Optional<Empleado> buscarEmpleado(String documento) {
        return listaEmpleados.stream()
                .filter(empleado -> empleado.getDocumento().equals(documento))
                .findFirst();
    }

    public Empleado buscarPorDocumento(String documento) {
        return listaEmpleados.stream()
                .filter(empleado -> empleado.getDocumento().equals(documento))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("No se encontró un empleado con el documento: " + documento));
    }

    public void mostrarEmpleados(){
        listaEmpleados.
                forEach(empleado -> JOptionPane.showMessageDialog(null, empleado.toString()));
    }

    public Optional<Empleado> empleadoMejorPagado(){
        return listaEmpleados.stream()
                .max((Comparator.comparing(Empleado :: calcularSalarioBruto) ));
    }

    public Optional<Empleado> empleadoMejorSalarioNeto(){
        return listaEmpleados.stream()
                .max((Comparator.comparing(Empleado :: calcularSalarioNeto) ));
    }

    public float calcularNominaTotal(){
        return (float) listaEmpleados.stream()
                .mapToDouble(Empleado :: calcularSalarioBruto)
                .sum();
    }

    public void obtenerResumenesPagos(){
            String resumen = listaEmpleados.stream()
                .map(Empleado :: generarResumenPago)
                    .map (Objects::toString)
                .reduce("", (acum, r) -> acum + r + "\n");
        JOptionPane.showMessageDialog(null, resumen);
    }

    public List<Empleado> empleadosConSalarioMayorA(double monto){
        return listaEmpleados.stream()
                .filter(empleado -> empleado.calcularSalarioNeto() > monto)
                .toList();
    }

    public List<Empleado> empleadoTemporalMasDe100Horas(){
        final int HORAS_POR_DIA = 8;
        final int LIMITE_HORAS = 100;

        return listaEmpleados.stream()
                .filter(e -> e instanceof EmpleadoTemporal Temp
                && (Temp.getDiasTrabajados() * HORAS_POR_DIA) > LIMITE_HORAS)
                .toList();
    }

    @Override
    public String toString() {
        return "Empresa = " +
                "nombre= " + nombre;
    }

}
