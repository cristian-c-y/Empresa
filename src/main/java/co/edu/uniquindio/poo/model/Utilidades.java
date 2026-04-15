package co.edu.uniquindio.poo.model;

import javax.swing.*;

public class Utilidades {

    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(JOptionPane.showInputDialog(mensaje));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Ingrese un número válido");
            }
        }
    }

     public static float leerFloat(String mensaje) {
            while (true) {
                try {
                    return Float.parseFloat(JOptionPane.showInputDialog(mensaje));
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Ingrese un número válido");
                }
            }
        }

    public static String leerNombre(String mensaje) {
        while (true) {
            String nombre = JOptionPane.showInputDialog(mensaje);

            if (nombre != null && nombre.matches("[a-zA-Z ]+")) {
                return nombre;
            } else {
                JOptionPane.showMessageDialog(null, "Ingrese un nombre válido (solo letras)");
            }
        }
    }

    public static String leerTexto(String mensaje) {
        while (true) {
            String dato = JOptionPane.showInputDialog(mensaje);

            if (dato != null && !dato.trim().isEmpty()) {
                return dato;
            } else {
                JOptionPane.showMessageDialog(null, "No puede estar vacío");
            }
        }
    }
}
