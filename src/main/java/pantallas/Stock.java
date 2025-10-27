/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pantallas;


import clases.Producto;
import clases.Logica.DAOProducto;
import clases.Conexion;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Stock extends JFrame {

    private JTable tblStock;
    private JButton btnBack, btnOlives, btnOliveOil, btnOliveOil2, btnOlives2, btnOlives3;
    private JLabel lblTitulo;
    private JPanel panelMain;

    public Stock() {
        setTitle("Stock de Productos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(750, 550);
        setLocationRelativeTo(null);
        setResizable(false);

        panelMain = new JPanel();
        panelMain.setBackground(new Color(204, 255, 255));
        panelMain.setLayout(null);
        add(panelMain);

        // Botón volver
        btnBack = new JButton(new ImageIcon(getClass().getResource("/imagenes/arrow-a-circle-pointing-left_1173.png")));
        btnBack.setBounds(15, 15, 40, 40);
        btnBack.addActionListener(e -> {
            Inicio inicio = new Inicio();
            inicio.setVisible(true);
            dispose();
        });
        panelMain.add(btnBack);

        // Título
        lblTitulo = new JLabel("PRODUCTOS");
        lblTitulo.setFont(new Font("Arial Black", Font.BOLD, 26));
        lblTitulo.setBounds(270, 20, 300, 50);
        panelMain.add(lblTitulo);

        // Botones con imágenes nuevas
        btnOlives = crearBotonImagen("/imagenes/olives.png", 60, 100);
        btnOliveOil = crearBotonImagen("/imagenes/olive-oil.png", 170, 100);
        btnOliveOil2 = crearBotonImagen("/imagenes/olive-oil.png", 280, 100);
        btnOlives2 = crearBotonImagen("/imagenes/olives.png", 390, 100);
        btnOlives3 = crearBotonImagen("/imagenes/olives.png", 500, 100);

        // Acciones
        btnOlives.addActionListener(e -> mostrarProductos());
        btnOliveOil.addActionListener(e -> mostrarProductos());
        btnOliveOil2.addActionListener(e -> mostrarProductos());
        btnOlives2.addActionListener(e -> mostrarProductos());
        btnOlives3.addActionListener(e -> mostrarProductos());

        // Tabla
        tblStock = new JTable();
        tblStock.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tblStock.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(tblStock);
        scrollPane.setBounds(60, 200, 600, 300);
        panelMain.add(scrollPane);

        mostrarProductos();
    }

    private JButton crearBotonImagen(String ruta, int x, int y) {
        JButton btn = new JButton();
        btn.setIcon(new ImageIcon(getClass().getResource(ruta)));
        btn.setBounds(x, y, 80, 80);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        panelMain.add(btn);
        return btn;
    }

    private void mostrarProductos() {
        DefaultTableModel modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Precio", "Stock"}, 0);
        tblStock.setModel(modelo);

        try {
            List<Producto> productos = DAOProducto.obtenerProductos();
            for (Producto p : productos) {
                modelo.addRow(new Object[]{
                    p.getId(),
                    p.getNombre(),
                    p.getPrecio(),
                    p.getStock()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al mostrar productos: " + e.getMessage());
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
        SwingUtilities.invokeLater(() -> new Stock().setVisible(true));
    }  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
