/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pantallas;

/**
 *
 * @author vidar
 */
import clases.Cliente;
import clases.CVenta;
import clases.Conexion;
import clases.Logica.DAOCliente;
import clases.Logica.DAOVenta;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Venta extends JFrame {

    private JTable tablaProductos, tablaVenta;
    private DefaultTableModel modeloProductos, modeloVenta;

    private JTextField txtBuscarNombre, txtIdProducto, txtCantidad;
    private JTextField txtNombre, txtEmail, txtTelefono;
    private JTextField txtSubTotal, txtIGV, txtTotal;

    private JComboBox<String> boxMetodoPago;
    private JButton btnAgregar, btnEliminar, btnVender;

    public Venta() {

        setTitle("Panel de Venta");
        setSize(1200, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // TÍTULO
        JLabel lblTitulo = new JLabel("Registrar Venta", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setOpaque(true);
        lblTitulo.setBackground(new Color(30, 144, 255));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setPreferredSize(new Dimension(100, 60));
        add(lblTitulo, BorderLayout.NORTH);

        // =============================
        // PANEL IZQUIERDO: PRODUCTOS
        // =============================
        JPanel panelIzquierda = new JPanel(new BorderLayout(10, 10));
        panelIzquierda.setBorder(BorderFactory.createTitledBorder("Productos Disponibles"));
        panelIzquierda.setPreferredSize(new Dimension(400, 500));

        // Buscador
        JPanel panelBuscar = new JPanel(new GridLayout(2, 1));
        txtBuscarNombre = new JTextField();
        txtBuscarNombre.setBorder(BorderFactory.createTitledBorder("Buscar por nombre"));
        panelBuscar.add(txtBuscarNombre);

        panelIzquierda.add(panelBuscar, BorderLayout.NORTH);

        // TABLA DE PRODUCTOS DISPONIBLES
        modeloProductos = new DefaultTableModel(new String[]{"ID", "Nombre", "Precio", "Stock"}, 0);
        tablaProductos = new JTable(modeloProductos);
        tablaProductos.setRowHeight(25);
        panelIzquierda.add(new JScrollPane(tablaProductos), BorderLayout.CENTER);

        add(panelIzquierda, BorderLayout.WEST);

        // =============================
        // PANEL CENTRAL: CARRITO
        // =============================
        JPanel panelCentro = new JPanel(new BorderLayout(10, 10));
        panelCentro.setBorder(BorderFactory.createTitledBorder("Carrito / Venta"));

        modeloVenta = new DefaultTableModel(new String[]{"ID", "Nombre", "Precio", "Cantidad", "Monto"}, 0);
        tablaVenta = new JTable(modeloVenta);
        tablaVenta.setRowHeight(25);
        panelCentro.add(new JScrollPane(tablaVenta), BorderLayout.CENTER);

        add(panelCentro, BorderLayout.CENTER);

        // =============================
        // PANEL ARRIBA DE CARRITO
        // =============================
        JPanel panelAgregar = new JPanel(new GridLayout(3, 2, 10, 10));

        txtIdProducto = new JTextField();
        txtIdProducto.setBorder(BorderFactory.createTitledBorder("ID Producto"));

        txtCantidad = new JTextField();
        txtCantidad.setBorder(BorderFactory.createTitledBorder("Cantidad"));

        btnAgregar = new JButton("Agregar");
        btnEliminar = new JButton("Eliminar");

        panelAgregar.add(txtIdProducto);
        panelAgregar.add(txtCantidad);
        panelAgregar.add(btnAgregar);
        panelAgregar.add(btnEliminar);

        panelCentro.add(panelAgregar, BorderLayout.NORTH);

        // =============================
        // PANEL DERECHO: CLIENTE + TOTALES
        // =============================
        JPanel panelDerecha = new JPanel();
        panelDerecha.setLayout(new BoxLayout(panelDerecha, BoxLayout.Y_AXIS));
        panelDerecha.setBorder(BorderFactory.createTitledBorder("Datos Cliente / Pago"));

        // Muy importante: ancho fijo para que no se aplasten
        panelDerecha.setPreferredSize(new Dimension(280, 0));

        txtNombre = new JTextField();
        txtNombre.setBorder(BorderFactory.createTitledBorder("Nombre"));
        panelDerecha.add(txtNombre);

        txtEmail = new JTextField();
        txtEmail.setBorder(BorderFactory.createTitledBorder("Email"));
        panelDerecha.add(txtEmail);

        txtTelefono = new JTextField();
        txtTelefono.setBorder(BorderFactory.createTitledBorder("Teléfono"));
        panelDerecha.add(txtTelefono);

        txtSubTotal = new JTextField();
        txtSubTotal.setEditable(false);
        txtSubTotal.setBorder(BorderFactory.createTitledBorder("Subtotal"));
        panelDerecha.add(txtSubTotal);

        txtIGV = new JTextField();
        txtIGV.setEditable(false);
        txtIGV.setBorder(BorderFactory.createTitledBorder("IGV"));
        panelDerecha.add(txtIGV);

        txtTotal = new JTextField();
        txtTotal.setEditable(false);
        txtTotal.setBorder(BorderFactory.createTitledBorder("Total"));
        panelDerecha.add(txtTotal);

        boxMetodoPago = new JComboBox<>(new String[]{
            "YAPE", "PLIN", "TRANSFERENCIA", "TARJETA DE DEBITO", "TARJETA DE CREDITO"
        });
        boxMetodoPago.setBorder(BorderFactory.createTitledBorder("Método de pago"));
        panelDerecha.add(boxMetodoPago);

        btnVender = new JButton("Registrar Venta");
        btnVender.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnVender.setBackground(new Color(0, 153, 51));
        btnVender.setForeground(Color.WHITE);
        panelDerecha.add(btnVender);

        add(panelDerecha, BorderLayout.EAST);

        panelDerecha.add(txtNombre);
        panelDerecha.add(txtEmail);
        panelDerecha.add(txtTelefono);
        panelDerecha.add(txtSubTotal);
        panelDerecha.add(txtIGV);
        panelDerecha.add(txtTotal);
        panelDerecha.add(boxMetodoPago);
        panelDerecha.add(btnVender);

        add(panelDerecha, BorderLayout.EAST);

        // ======================================
        // EVENTOS
        // ======================================

        // BUSCAR PRODUCTO
        txtBuscarNombre.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                buscarProductos();
            }
        });

        // CLICK EN TABLA PRODUCTOS → CARGAR EN CAMPOS
        tablaProductos.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tablaProductos.getSelectedRow();
                txtIdProducto.setText(modeloProductos.getValueAt(fila, 0).toString());
            }
        });

        btnAgregar.addActionListener(e -> agregarProducto());
        btnEliminar.addActionListener(e -> eliminarProducto());
        btnVender.addActionListener(e -> registrarVenta());

        cargarProductos();
    }

    // ============================================
    // MÉTODOS
    // ============================================

    private void cargarProductos() {
        modeloProductos.setRowCount(0);
        try (Connection con = new Conexion().establecerConexion()) {
            String sql = "SELECT * FROM PRODUCTO ORDER BY id ASC";
            ResultSet rs = con.prepareStatement(sql).executeQuery();

            while (rs.next()) {
                modeloProductos.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error cargando productos: " + e.getMessage());
        }
    }

    private void buscarProductos() {
        String nombre = txtBuscarNombre.getText().trim();

        modeloProductos.setRowCount(0);

        try (Connection con = new Conexion().establecerConexion()) {

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM PRODUCTO WHERE nombre LIKE ?"
            );
            ps.setString(1, "%" + nombre + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modeloProductos.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al buscar: " + e.getMessage());
        }
    }

    private void agregarProducto() {
        String id = txtIdProducto.getText();
        String cant = txtCantidad.getText();

        if (id.isEmpty() || cant.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete ID y cantidad.");
            return;
        }

        int cantidad = Integer.parseInt(cant);

        try (Connection con = new Conexion().establecerConexion()) {

            PreparedStatement ps = con.prepareStatement(
                    "SELECT nombre, precio, stock FROM PRODUCTO WHERE id=?"
            );
            ps.setInt(1, Integer.parseInt(id));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int stock = rs.getInt("stock");
                if (cantidad > stock) {
                    JOptionPane.showMessageDialog(this, "Stock insuficiente.");
                    return;
                }

                String nombre = rs.getString("nombre");
                double precio = rs.getDouble("precio");

                modeloVenta.addRow(new Object[]{
                        id, nombre, precio, cantidad, precio * cantidad
                });

                calcularTotales();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al agregar: " + e.getMessage());
        }
    }

    private void eliminarProducto() {
        int fila = tablaVenta.getSelectedRow();
        if (fila >= 0) {
            modeloVenta.removeRow(fila);
            calcularTotales();
        }
    }

    private void calcularTotales() {
        double subtotal = 0;

        for (int i = 0; i < modeloVenta.getRowCount(); i++) {
            subtotal += Double.parseDouble(modeloVenta.getValueAt(i, 4).toString());
        }

        double igv = subtotal * 0.18;
        double total = subtotal + igv;

        txtSubTotal.setText(String.format("%.2f", subtotal));
        txtIGV.setText(String.format("%.2f", igv));
        txtTotal.setText(String.format("%.2f", total));
    }

    private void registrarVenta() {
        if (modeloVenta.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No hay productos en la venta.");
            return;
        }

        String nombre = txtNombre.getText();
        String email = txtEmail.getText();
        String telefono = txtTelefono.getText();

        if (nombre.isEmpty() || email.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete los datos del cliente.");
            return;
        }

        DAOCliente daoCliente = new DAOCliente();
        Cliente c = new Cliente();
        c.setNombre(nombre);
        c.setCorreo(email);
        c.setTelefono(telefono);

        daoCliente.guardarClienteSinDocumento(c);
        int id_cliente = daoCliente.obtenerUltimoIdCliente();

        DAOVenta daoVenta = new DAOVenta();

        CVenta v = new CVenta();
        v.setSub_total(Double.parseDouble(txtSubTotal.getText()));
        v.setIgv(Double.parseDouble(txtIGV.getText()));
        v.setTotal(Double.parseDouble(txtTotal.getText()));
        v.setFecha(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        v.setId_cliente(id_cliente);
        v.setId_metodo_pago(daoVenta.obtenerCodigoMetodoPago(
                boxMetodoPago.getSelectedItem().toString()
        ));

        daoVenta.guardarVenta(v);

        JOptionPane.showMessageDialog(this, "¡Venta registrada con éxito!");
        limpiarVenta();
    }

    private void limpiarVenta() {
        modeloVenta.setRowCount(0);
        txtSubTotal.setText("");
        txtIGV.setText("");
        txtTotal.setText("");
        txtNombre.setText("");
        txtEmail.setText("");
        txtTelefono.setText("");
        txtCantidad.setText("");
        txtIdProducto.setText("");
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

   
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Venta().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
