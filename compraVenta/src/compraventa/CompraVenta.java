package compraventa;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
//*Integrantes del equipo
    //* Roman Arturo Gatica Peon Valdez
    //* Téllez López Gael Aramia
    //* Rojas Perez Obed Yael 
    //* Antonio Hernández Carlos
    //* Serrano Morales Erik

public class CompraVenta {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Sistema de Gestión");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        
        JPanel panel = new JPanel(new GridLayout(3, 1));
        
        JButton btnPersonal = new JButton("Gestión de Personal");
        JButton btnClientes = new JButton("Gestión de Clientes");
        JButton btnProveedores = new JButton("Gestión de Proveedores");
        
        panel.add(btnPersonal);
        panel.add(btnClientes);
        panel.add(btnProveedores);
        
        // Acción para el botón de Personal
        btnPersonal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new personalGUI().setVisible(true);
            }
        });
         btnClientes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ClientesGUI().setVisible(true);
            }
        });
          btnProveedores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ProveedoresGUI().setVisible(true);
            }
        });
           
        frame.add(panel);
        frame.setVisible(true);
    }
}