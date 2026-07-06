package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.table.DefaultTableModel;

import connBbdd.connOpen;

public class movieDAO {
	private connOpen conexion = new connOpen();

    public DefaultTableModel listarDatos(String sql) {
        DefaultTableModel modelo = new DefaultTableModel();
        try {
            Connection con = conexion.open();
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();
                
                for (int i = 1; i <= columnCount; i++) {
                    modelo.addColumn(metaData.getColumnName(i));
                }
                
                while (rs.next()) {
                    Object[] fila = new Object[columnCount];
                    for (int i = 1; i <= columnCount; i++) {
                        fila[i - 1] = rs.getObject(i);
                    }
                    modelo.addRow(fila);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en DAO al listar datos: " + e.getMessage());
        }
        return modelo;
    }

    public boolean guardarGenero(String name) {
String sqlInsert = "INSERT INTO netflix.genre (name) VALUES (?);";
        
        try {
            Connection con = conexion.open();
            try (PreparedStatement ps = con.prepareStatement(sqlInsert)) {
                ps.setString(1, name.toUpperCase());
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean guardarPelicula(int idGenre, String title, String summary, int year, int duration) {
        String sqlInsert = "INSERT INTO netflix.movie (id_genre, title, summary, year, duration) VALUES (?, ?, ?, ?, ?);";
        
        try {
            Connection con = conexion.open();
            try (PreparedStatement ps = con.prepareStatement(sqlInsert)) {
                ps.setInt(1, idGenre);
                ps.setString(2, title);
                ps.setString(3, summary);
                ps.setInt(4, year);
                ps.setInt(5, duration);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void buscarGenerosCombo(javax.swing.JComboBox<String> cbGenre, ArrayList<Integer> listaIds) {
        String sql = "SELECT id_genre, name FROM netflix.genre;";
        cbGenre.removeAllItems();
        listaIds.clear();
        try {
            Connection con = conexion.open();
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    listaIds.add(rs.getInt("id_genre"));
                    cbGenre.addItem(rs.getString("name"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en DAO al cargar géneros: " + e.getMessage());
        }
   }

}
