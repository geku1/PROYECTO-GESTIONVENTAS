/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pantallas;

import clases.Conexion;
import clases.Producto;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author vidar
 */
public class CRUDADMIN1 extends javax.swing.JFrame {
 private JTable tablaProductos;
    private JTextField txtId, txtNombre, txtPrecio, txtStock;
    private JButton btnAgregar, btnEditar, btnEliminar, btnActualizar;
    private DefaultTableModel modelo;

    public CRUDADMIN1() {
        setTitle("Panel de Administración - Gestión de Productos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ===========================
        // ENCABEZADO
        // ===========================
        JLabel lblTitulo = new JLabel("Gestión de Productos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setOpaque(true);
        lblTitulo.setBackground(new Color(33, 150, 243));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setPreferredSize(new Dimension(100, 60));
        add(lblTitulo, BorderLayout.NORTH);

        // ===========================
        // PANEL CENTRAL
        // ===========================
        JPanel panelCentro = new JPanel(new BorderLayout(10, 10));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(panelCentro, BorderLayout.CENTER);

        // Tabla
        modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Precio", "Stock"}, 0);
        tablaProductos = new JTable(modelo);
        tablaProductos.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(tablaProductos);
        panelCentro.add(scroll, BorderLayout.CENTER);

        // ===========================
        // PANEL DE FORMULARIO
        // ===========================
        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Producto"));

        panelFormulario.add(new JLabel("ID:"));
        txtId = new JTextField();
        txtId.setEditable(false);
        panelFormulario.add(txtId);

        panelFormulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Precio:"));
        txtPrecio = new JTextField();
        panelFormulario.add(txtPrecio);

        panelFormulario.add(new JLabel("Stock:"));
        txtStock = new JTextField();
        panelFormulario.add(txtStock);

        panelCentro.add(panelFormulario, BorderLayout.NORTH);

        // ===========================
        // PANEL DE BOTONES
        // ===========================
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        btnAgregar = new JButton("Agregar");
        btnEditar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");
        btnActualizar = new JButton("Actualizar Tabla");

        for (JButton btn : new JButton[]{btnAgregar, btnEditar, btnEliminar, btnActualizar}) {
            btn.setBackground(new Color(33, 150, 243));
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setFocusPainted(false);
            panelBotones.add(btn);
        }

        add(panelBotones, BorderLayout.SOUTH);

        // ===========================
        // EVENTOS
        // ===========================
        btnAgregar.addActionListener(e -> agregarProducto());
        btnEditar.addActionListener(e -> editarProducto());
        btnEliminar.addActionListener(e -> eliminarProducto());
        btnActualizar.addActionListener(e -> mostrarProductos());

        tablaProductos.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                int fila = tablaProductos.getSelectedRow();
                if (fila >= 0) {
                    txtId.setText(tablaProductos.getValueAt(fila, 0).toString());
                    txtNombre.setText(tablaProductos.getValueAt(fila, 1).toString());
                    txtPrecio.setText(tablaProductos.getValueAt(fila, 2).toString());
                    txtStock.setText(tablaProductos.getValueAt(fila, 3).toString());
                }
            }
        });

        mostrarProductos();
    }

    // ===========================
    // MÉTODOS CRUD
    // ===========================
    private void mostrarProductos() {
        modelo.setRowCount(0);
        try (Connection conn = new Conexion().establecerConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM PRODUCTO ORDER BY id ASC")) {

            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getDouble("precio"),
                    rs.getInt("stock")
                };
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al mostrar productos: " + e.getMessage());
        }
    }

    private void agregarProducto() {
        String nombre = txtNombre.getText();
        double precio;
        int stock;
        try {
            precio = Double.parseDouble(txtPrecio.getText());
            stock = Integer.parseInt(txtStock.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio o stock inválido.");
            return;
        }

        String sql = "INSERT INTO PRODUCTO(nombre, precio, stock) VALUES (?, ?, ?)";
        try (Connection conn = new Conexion().establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setInt(3, stock);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Producto agregado exitosamente.");
            mostrarProductos();
            limpiarCampos();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al agregar: " + e.getMessage());
        }
    }

    private void editarProducto() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla.");
            return;
        }
        int id = Integer.parseInt(txtId.getText());
        String nombre = txtNombre.getText();
        double precio;
        int stock;
        try {
            precio = Double.parseDouble(txtPrecio.getText());
            stock = Integer.parseInt(txtStock.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio o stock inválido.");
            return;
        }

        String sql = "UPDATE PRODUCTO SET nombre=?, precio=?, stock=? WHERE id=?";
        try (Connection conn = new Conexion().establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setInt(3, stock);
            ps.setInt(4, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Producto actualizado correctamente.");
            mostrarProductos();
            limpiarCampos();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al editar: " + e.getMessage());
        }
    }

    private void eliminarProducto() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto para eliminar.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        int id = Integer.parseInt(txtId.getText());
        String sql = "DELETE FROM PRODUCTO WHERE id=?";
        try (Connection conn = new Conexion().establecerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Producto eliminado correctamente.");
            mostrarProductos();
            limpiarCampos();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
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
    /* Configurar el tema Nimbus (opcional) */
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (Exception ex) {
        java.util.logging.Logger.getLogger(CRUDADMIN1.class.getName())
                .log(java.util.logging.Level.SEVERE, null, ex);
    }

    // Crear y mostrar una sola instancia de la ventana
    SwingUtilities.invokeLater(() -> new CRUDADMIN1().setVisible(true));
    }}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
