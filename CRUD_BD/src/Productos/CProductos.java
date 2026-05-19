/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Productos;

import conexion.ConexionBD;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CProductos {
    ConexionBD conBD = new ConexionBD();
    Connection con;
    Statement st;
    ResultSet rs;

    // 🧹 Limpiar campos de texto
    public void LimpiarCampos(JTextField txtId, JTextField txtNombre, JTextField txtDesc, JTextField txtPrecio) {
        txtId.setText("");
        txtNombre.setText("");
        txtDesc.setText("");
        txtPrecio.setText("");
    }

    // 📊 Cargar y mostrar todos los productos en la tabla
    public void MostrarProducto(JTable tabla) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Descripción");
        modelo.addColumn("Precio");
        tabla.setModel(modelo);

        String consulta = "SELECT * FROM productos";
        try {
            con = conBD.EstablecerConexion();
            st = con.createStatement();
            rs = st.executeQuery(consulta);

            while (rs.next()) {
                Object[] fila = new Object[4];
                fila[0] = rs.getInt("id");
                fila[1] = rs.getString("nombreProducto");
                fila[2] = rs.getString("descripcionProducto");
                fila[3] = rs.getDouble("precioProducto");
                modelo.addRow(fila);
            }
            tabla.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar datos: " + e.getMessage());
        }
    }

    // 📥 Cargar datos de la fila seleccionada a los campos
    public void seleccionarProducto(JTable tabla, JTextField txtId, JTextField txtNombre, JTextField txtDesc, JTextField txtPrecio) {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            txtId.setText(tabla.getValueAt(fila, 0).toString());
            txtNombre.setText(tabla.getValueAt(fila, 1).toString());
            txtDesc.setText(tabla.getValueAt(fila, 2).toString());
            txtPrecio.setText(tabla.getValueAt(fila, 3).toString());
        } else {
            JOptionPane.showMessageDialog(null, "Selecciona una fila primero");
        }
    }

    // 💾 Guardar NUEVO producto
    public void GuardarProducto(JTextField txtNombre, JTextField txtDesc, JTextField txtPrecio) {
        try {
            String nombre = txtNombre.getText();
            String desc = txtDesc.getText();
            double precio = Double.parseDouble(txtPrecio.getText());

            String consulta = "INSERT INTO productos (nombreProducto, descripcionProducto, precioProducto) VALUES (?, ?, ?)";
            
            con = conBD.EstablecerConexion();
            PreparedStatement pst = con.prepareStatement(consulta);
            pst.setString(1, nombre);
            pst.setString(2, desc);
            pst.setDouble(3, precio);
            pst.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "✅ Producto guardado correctamente");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ Error al guardar: " + e.getMessage());
        }
    }

    // ✏️ Modificar producto EXISTENTE
    public void ModificarProducto(JTextField txtId, JTextField txtNombre, JTextField txtDesc, JTextField txtPrecio) {
        try {
            int id = Integer.parseInt(txtId.getText());
            String nombre = txtNombre.getText();
            String desc = txtDesc.getText();
            double precio = Double.parseDouble(txtPrecio.getText());

            String consulta = "UPDATE productos SET nombreProducto=?, descripcionProducto=?, precioProducto=? WHERE id=?";
            
            con = conBD.EstablecerConexion();
            PreparedStatement pst = con.prepareStatement(consulta);
            pst.setString(1, nombre);
            pst.setString(2, desc);
            pst.setDouble(3, precio);
            pst.setInt(4, id);
            pst.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "✅ Producto modificado correctamente");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ Error al modificar: " + e.getMessage());
        }
    }

    // 🗑️ Eliminar producto
    public void EliminarProducto(JTextField txtId) {
        try {
            int id = Integer.parseInt(txtId.getText());

            String consulta = "DELETE FROM productos WHERE id=?";
            
            con = conBD.EstablecerConexion();
            PreparedStatement pst = con.prepareStatement(consulta);
            pst.setInt(1, id);
            pst.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "✅ Producto eliminado correctamente");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ Error al eliminar: " + e.getMessage());
        }
    }
}