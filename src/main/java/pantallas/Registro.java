/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pantallas;

import clases.Conexion;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Registro extends JFrame {

    private JTable tablaVentas;
    private DefaultTableModel modelo;

    public Registro() {

        setTitle("Registro de Ventas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ==========================
        // ENCABEZADO
        // ==========================
        JLabel titulo = new JLabel("Registro de Ventas", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titulo.setOpaque(true);
        titulo.setBackground(new Color(33, 150, 243));
        titulo.setForeground(Color.WHITE);
        titulo.setPreferredSize(new Dimension(100, 60));
        add(titulo, BorderLayout.NORTH);

        // ==========================
        // TABLA
        // ==========================
        modelo = new DefaultTableModel(
            new String[]{"ID Venta", "Cliente", "Correo", "Teléfono",
                         "Método Pago", "Subtotal", "IGV", "Total", "Fecha"},
            0
        );

        tablaVentas = new JTable(modelo);
        tablaVentas.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(tablaVentas);
        add(scroll, BorderLayout.CENTER);

        // ==========================
        // BOTONES
        // ==========================
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JButton btnActualizar = new JButton("Actualizar");
        JButton btnVolver = new JButton("Volver");

        btnActualizar.addActionListener(e -> cargarVentas());
        btnVolver.addActionListener(e -> {
            new Inicio().setVisible(true);
            dispose();
        });

        panelBotones.add(btnActualizar);
        panelBotones.add(btnVolver);

        add(panelBotones, BorderLayout.SOUTH);

        // ==========================
        // CARGA INICIAL
        // ==========================
        cargarVentas();
    }

    // ==========================
    // CONSULTA SQL REAL
    // ==========================
    private void cargarVentas() {

        DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID Venta", "Cliente", "Correo", "Teléfono",
                         "Método Pago", "Subtotal", "IGV", "Total", "Fecha"},
            0
        );

        Conexion conn = new Conexion();
        Connection con = conn.establecerConexion();

        try {

            String sql =
                "SELECT v.id, c.nombre AS cliente, c.correo, c.telefono, " +
                "m.tipo AS metodo_pago, v.sub_total, v.igv, v.total, v.fecha " +
                "FROM venta v " +
                "INNER JOIN clientes c ON v.id_cliente = c.id " +
                "INNER JOIN metodo_pago m ON v.id_metodo_pago = m.id_metodo_pago " +
                "ORDER BY v.id DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("cliente"),
                    rs.getString("correo"),
                    rs.getString("telefono"),
                    rs.getString("metodo_pago"),
                    rs.getDouble("sub_total"),
                    rs.getDouble("igv"),
                    rs.getDouble("total"),
                    rs.getTimestamp("fecha")
                });
            }

            // CORRECTO:
            tablaVentas.setModel(modelo);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Error cargando ventas: " + e.getMessage());
        }
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        new Registro().setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
