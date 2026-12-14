package com.llanquihuetour.ui;

import com.llanquihuetour.data.GestorServicios;
import com.llanquihuetour.model.Registrable;
import com.llanquihuetour.model.Reserva;
import com.llanquihuetour.model.ServicioTuristico;
import com.llanquihuetour.model.Trabajadores;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    private CardLayout cartas = new CardLayout();
    private JPanel contenedor = new JPanel(cartas);

    //Aquí se guardan los trabajadores y reservas que se ingresan
    private List<Registrable> registros = new ArrayList<>();

    private JComboBox<ServicioTuristico> comboTours = new JComboBox<>();
    private JTextArea areaResumen = new JTextArea();

    public VentanaPrincipal() {
        //Los tours que se pueden elegir en la reserva salen de GestorServicios
        GestorServicios gestor = new GestorServicios();
        gestor.cargarServicios();
        for (ServicioTuristico tour : gestor.getServicios()) {
            comboTours.addItem(tour);
        }

        contenedor.add(crearPanelMenu(), "MENU");
        contenedor.add(crearPanelTrabajador(), "TRABAJADOR");
        contenedor.add(crearPanelReserva(), "RESERVA");
        contenedor.add(crearPanelResumen(), "RESUMEN");
        add(contenedor);

        setTitle("REGISTRO LLANQUIHUE TOUR");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    //PANEL DE MENU
    private JPanel crearPanelMenu() {
        JPanel panel = new JPanel();

        JButton btnTrabajador = new JButton("Ingresar trabajador");
        btnTrabajador.addActionListener(e -> cartas.show(contenedor, "TRABAJADOR"));
        panel.add(btnTrabajador);

        JButton btnReserva = new JButton("Ingresar reserva");
        btnReserva.addActionListener(e -> cartas.show(contenedor, "RESERVA"));
        panel.add(btnReserva);

        JButton btnResumen = new JButton("Mostrar Resumen");
        btnResumen.addActionListener(e -> {
            StringBuilder texto = new StringBuilder();
            for (Registrable r : registros) {
                texto.append(r).append("\n");
            }
            areaResumen.setText(texto.toString());
            cartas.show(contenedor, "RESUMEN");
        });
        panel.add(btnResumen);

        return panel;
    }

    //PANEL INGRESAR TRABAJADOR
    private JPanel crearPanelTrabajador() {
        JTextField txtNombre = new JTextField();
        JTextField txtIdioma = new JTextField();
        JTextField txtCargo = new JTextField();
        JTextField txtEdad = new JTextField();
        JTextField txtSueldo = new JTextField();

        JButton btnGuardar = new JButton("Guardar Registro");
        btnGuardar.addActionListener(e -> {
            try {
                registros.add(new Trabajadores(
                        txtNombre.getText(),
                        txtIdioma.getText(),
                        txtCargo.getText(),
                        Integer.parseInt(txtEdad.getText().trim()),
                        Integer.parseInt(txtSueldo.getText().trim())));

                JOptionPane.showMessageDialog(this, "Trabajador guardado.");
                txtNombre.setText("");
                txtIdioma.setText("");
                txtCargo.setText("");
                txtEdad.setText("");
                txtSueldo.setText("");
                cartas.show(contenedor, "MENU");
            } catch (NumberFormatException ex) { // va primero: es un tipo de IllegalArgumentException
                JOptionPane.showMessageDialog(this, "La edad y el sueldo deben ser números enteros.");
            } catch (IllegalArgumentException ex) { // mensajes de validación de la clase Trabajadores
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Idioma:"));
        panel.add(txtIdioma);
        panel.add(new JLabel("Cargo:"));
        panel.add(txtCargo);
        panel.add(new JLabel("Edad:"));
        panel.add(txtEdad);
        panel.add(new JLabel("Sueldo:"));
        panel.add(txtSueldo);
        panel.add(btnGuardar);
        panel.add(crearBotonAtras());
        return panel;
    }

    //PANEL INGRESAR RESERVA
    private JPanel crearPanelReserva() {
        JTextField txtCliente = new JTextField();
        JTextField txtPersonas = new JTextField();

        JButton btnGuardar = new JButton("Guardar Registro");
        btnGuardar.addActionListener(e -> {
            try {
                ServicioTuristico tour = (ServicioTuristico) comboTours.getSelectedItem();
                int personas = Integer.parseInt(txtPersonas.getText().trim());

                Reserva reserva = new Reserva(txtCliente.getText(), personas, tour);
                reserva.setNombreCliente(txtCliente.getText());//Se llaman los setters para aplicar las validaciones
                reserva.setCantidadPersonas(personas);
                registros.add(reserva);

                JOptionPane.showMessageDialog(this, "Reserva guardada.");
                txtCliente.setText("");
                txtPersonas.setText("");
                cartas.show(contenedor, "MENU");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "La cantidad de personas debe ser un número entero.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(new JLabel("Nombre del cliente:"));
        panel.add(txtCliente);
        panel.add(new JLabel("Cantidad de personas:"));
        panel.add(txtPersonas);
        panel.add(new JLabel("Tour:"));
        panel.add(comboTours);          //Permite añadir un desplegable con todos los tours disponibles de GestorServicios
        panel.add(btnGuardar);
        panel.add(crearBotonAtras());
        return panel;
    }

    //PANEL MOSTRAR RESUMEN
    private JPanel crearPanelResumen() {
        areaResumen.setEditable(false);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(areaResumen), BorderLayout.CENTER);
        panel.add(crearBotonAtras(), BorderLayout.SOUTH);
        return panel;
    }

    //BOTON ATRAS (se usa en las tres pantallas)
    private JButton crearBotonAtras() {
        JButton btnAtras = new JButton("Atrás");
        btnAtras.addActionListener(e -> cartas.show(contenedor, "MENU"));
        return btnAtras;
    }
}