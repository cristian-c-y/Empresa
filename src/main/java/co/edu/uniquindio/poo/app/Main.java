package co.edu.uniquindio.poo.app;
import co.edu.uniquindio.poo.model.CategoriaEmpleado;
import co.edu.uniquindio.poo.model.Empresa;
import co.edu.uniquindio.poo.model.Utilidades;

import javax.swing.*;

public class Main {
    public static void main( String[] args) {

        Empresa empresa = new Empresa("PASTEL");

        int option;

        do {
            option = Integer.parseInt(JOptionPane.showInputDialog(
                    "------------ MENU ------------ \n" +
                            "1. Registrar empleado de planta\n" +
                            "2. Registrar empleado temporal\n" +
                            "3. Registrar empleado de ventas\n" +
                            "4. Mostrar todos los empleados\n" +
                            "5. Buscar empleado por documento\n" +
                            "6. Mostrar empleado con mayor salario neto\n" +
                            "7. Mostrar nomina total de la empresa\n" +
                            "8. Mostrar resumen de pago de un empleado\n" +
                            "9. Salir"
            ));
            switch (option){

                case 1 :
                    String nombre = Utilidades.leerNombre("Ingrese el nombre:");
                    String documento = Utilidades.leerTexto("Ingrese el documento:");
                    int edad = Utilidades.leerEntero("Ingrese la edad:");
                    float salarioBase = Utilidades.leerFloat("Ingrese el salario:");
                    CategoriaEmpleado categoria =(CategoriaEmpleado) JOptionPane.showInputDialog(
                            null,
                            "Seleccione la categoría:",
                            "Categoría",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            CategoriaEmpleado.values(),
                            CategoriaEmpleado.JUNIOR
                    );
                    float descuentoSalud = Utilidades.leerFloat("Ingrese el descuento de salud:");
                    float descuentoPension = Utilidades.leerFloat("Ingrese el descuento de pensión:");
                    String cargo = JOptionPane.showInputDialog("Ingrese el cargo:");
                    int horasExtra = Utilidades.leerEntero("Ingrese las horas extra:");
                    int valorHoraExtra = Utilidades.leerEntero("Ingrese el valor de la hora extra:");
                    int auxilioTransporte = Utilidades.leerEntero("Ingrese el auxilio de transporte:");

                    boolean registradoPlanta = empresa.registrarEmpleadoPlanta(
                            nombre, documento, edad, salarioBase, categoria,
                            descuentoSalud, descuentoPension, cargo,
                            horasExtra, valorHoraExtra, auxilioTransporte
                    );

                    try {

                    JOptionPane.showMessageDialog(null,
                            registradoPlanta ? "Empleado de planta registrado exitosamente" : "Error: El empleado ya existe");
                    } catch (IllegalArgumentException e) {
                        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    nombre = Utilidades.leerNombre("Ingrese el nombre:");
                    documento = Utilidades.leerTexto("Ingrese el documento:");
                    edad = Utilidades.leerEntero("Ingrese la edad:");
                    salarioBase = Utilidades.leerFloat("Ingrese el salario:");
                    categoria =(CategoriaEmpleado) JOptionPane.showInputDialog(
                            null,
                            "Seleccione la categoría:",
                            "Categoría",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            CategoriaEmpleado.values(),
                            CategoriaEmpleado.JUNIOR
                    );
                    descuentoSalud = Utilidades.leerFloat("Ingrese el descuento de salud:");
                    descuentoPension = Utilidades.leerFloat("Ingrese el descuento de pensión:");
                    int diasTrabajados = Utilidades.leerEntero("Ingrese los días trabajados:");
                    float valorDia = Utilidades.leerFloat("Ingrese el valor del día:");

                    boolean registradoTemporal = empresa.registrarEmpleadoTemporal(
                            nombre, documento, edad, salarioBase, categoria,
                            descuentoSalud, descuentoPension, diasTrabajados, valorDia
                    );
                    try {

                        JOptionPane.showMessageDialog(null,
                                registradoTemporal ? "Empleado temporal ha sido registrado exitosamente" : "Error: El empleado ya existe");
                    } catch (IllegalArgumentException e) {
                        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    nombre = Utilidades.leerNombre("Ingrese el nombre:");
                    documento = Utilidades.leerTexto("Ingrese el documento:");
                    edad = Utilidades.leerEntero("Ingrese la edad:");
                    salarioBase = Utilidades.leerFloat("Ingrese el salario:");
                    categoria =(CategoriaEmpleado) JOptionPane.showInputDialog(
                            null,
                            "Seleccione la categoría:",
                            "Categoría",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            CategoriaEmpleado.values(),
                            CategoriaEmpleado.JUNIOR
                    );
                    descuentoSalud = Utilidades.leerFloat("Ingrese el descuento de salud:");
                    descuentoPension = Utilidades.leerFloat("Ingrese el descuento de pensión:");
                    int totalVentas = Utilidades.leerEntero("Ingrese el total de ventas:");
                    float porcentajeComision = Utilidades.leerFloat("Ingrese el porcentaje de comisión (entre 0 y 1):");

                        boolean registradoVenta = empresa.registrarEmpleadoVenta(
                                nombre, documento, edad, salarioBase, categoria,
                                descuentoSalud, descuentoPension, totalVentas, porcentajeComision
                        );
                    try {

                        JOptionPane.showMessageDialog(null,
                                registradoVenta ? "Empleado de venta registrado exitosamente" : "Error: El empleado ya existe");
                    } catch (IllegalArgumentException e) {
                        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                    }
                    break;

                case 4:
                    empresa.mostrarEmpleados();
                    break;

                case 5:
                    documento = JOptionPane.showInputDialog("Ingrese el documento del empleado a buscar:");
                    empresa.buscarEmpleado(documento)
                            .ifPresentOrElse(
                                    empleado -> JOptionPane.showMessageDialog(null, empleado.toString()),
                                    () -> JOptionPane.showMessageDialog(null, "Empleado no encontrado")
                            );
                    break;

                case 6:
                    empresa.empleadoMejorSalarioNeto()
                            .ifPresentOrElse(
                                    empleado -> JOptionPane.showMessageDialog(null, "Empleado con mayor salario neto:\n" + empleado.toString()),
                                    () -> JOptionPane.showMessageDialog(null, "No hay empleados registrados")
                            );

                case 7:
                    float nominaTotal = empresa.calcularNominaTotal();
                    JOptionPane.showMessageDialog(null, "La nómina total de la empresa es: " + nominaTotal);
                    break;

                case 8:
                    empresa.obtenerResumenesPagos();
                    break;
            }
        } while (option != 9);


    }
}
