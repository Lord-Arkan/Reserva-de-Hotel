package Controlador;

import Configuracion.Conexion;
import Modelo.Vproducto;
import Dao.IDAO;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Fproducto implements IDAO<Vproducto> {

    private Conexion mysql = new Conexion();
    private Connection cn = mysql.conectar();
    private String sSQL = "";
    public Integer totalregistros;

    @Override
    // Función para mostrar productos en una tabla
    public DefaultTableModel mostrar(String buscar) {
        DefaultTableModel modelo;

        // Definición de los títulos de las columnas de la tabla
        String[] titulos = {"ID", "Producto", "Descripcion", "Unidad Medida", "precio Venta"};

        String[] registro = new String[5];

        this.totalregistros = 0;
        modelo = new DefaultTableModel(null, titulos);

        // Consulta SQL para seleccionar productos que coincidan con el nombre especificado en la búsqueda
        this.sSQL = "SELECT * FROM producto WHERE nombre LIKE '%" + buscar + "%' ORDER BY idproducto desc";

        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sSQL);

            // Llenar el modelo de la tabla con los resultados de la consulta
            while (rs.next()) {
                registro[0] = rs.getString("idproducto");
                registro[1] = rs.getString("nombre");
                registro[2] = rs.getString("descripcion");
                registro[3] = rs.getString("unidad_medida");
                registro[4] = rs.getString("precio_venta");

                totalregistros++;
                modelo.addRow(registro);
            }
            return modelo;
        } catch (SQLException e) { // Imprimir la traza de error en la consola
            JOptionPane.showMessageDialog(null, e);
            return null; // Devuelve null en caso de error
        }
    }

    @Override
    // Función para insertar un nuevo producto en la base de datos
    public boolean insertar(Vproducto dts) {
        sSQL = "INSERT INTO producto (nombre, descripcion, unidad_medida, precio_venta) "
                + "VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement pst = cn.prepareStatement(sSQL);

            pst.setString(1, dts.getNombre());
            pst.setString(2, dts.getDescripcion());
            pst.setString(3, dts.getUnidad_medida());
            pst.setDouble(4, dts.getPrecio_venta());

            int n = pst.executeUpdate();

            return n != 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
            return false;
        }
    }

    @Override
    // Función para editar un producto existente en la base de datos
    public boolean editar(Vproducto dts) {
        sSQL = "UPDATE producto SET nombre=?, descripcion=?, unidad_medida=?, precio_venta=? WHERE idproducto=?";

        try {
            PreparedStatement pst = cn.prepareStatement(sSQL);
            pst.setString(1, dts.getNombre());
            pst.setString(2, dts.getDescripcion());
            pst.setString(3, dts.getUnidad_medida());
            pst.setDouble(4, dts.getPrecio_venta());
            pst.setInt(5, dts.getIdproducto());

            int n = pst.executeUpdate();

            return n != 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
            return false;
        }
    }

    @Override
    // Función para eliminar un producto de la base de datos
    public boolean eliminar(Vproducto dts) {
        sSQL = "DELETE FROM producto WHERE idproducto = ?";
        try {
            PreparedStatement pst = cn.prepareStatement(sSQL);
            pst.setInt(1, dts.getIdproducto());

            int n = pst.executeUpdate();

            return n != 0;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
            return false;
        }
    }
}
