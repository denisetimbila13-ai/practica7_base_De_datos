package controller;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import model.movieDAO;

public class cinemaController {
	private movieDAO dao = new movieDAO();

    public DefaultTableModel obtenerModeloTabla(String sql) {
        return dao.listarDatos(sql);
    }

    public boolean insertarGenero(String name) {
        return dao.guardarGenero(name);
    }

    public boolean insertarPelicula(int idGenre, String title, String summary, int year, int duration) {
        return dao.guardarPelicula(idGenre, title, summary, year, duration);
    }

    public void cargarComboGeneros(javax.swing.JComboBox<String> cbGenre, ArrayList<Integer> listaIds) {
        dao.buscarGenerosCombo(cbGenre, listaIds);
    }
} 
