package view;

import java.awt.EventQueue;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import controller.cinemaController;

public class interfaz_consulta extends JFrame {
		private JPanel contentPane;
	    public JTextField txtConsulta;
	    public JTextField txtFiltro;
	    public JTable tblResultados;
	    public JRadioButton rbMovies;
	    public JRadioButton rbGenres;
	    public ButtonGroup grupoRadio;
	    public cinemaController controlador = new cinemaController();

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	

	    public static void main(String[] args) {
	        EventQueue.invokeLater(() -> {
	            try {
	                interfaz_consulta frame = new interfaz_consulta();
	                frame.setVisible(true);
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        });
	    }

	    public interfaz_consulta() {
	        setTitle("SISTEMA MOVIE - MAIN");
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setBounds(100, 100, 750, 500);
	        setLocationRelativeTo(null);
	        contentPane = new JPanel();
	        contentPane.setLayout(null);
	        setContentPane(contentPane);

	        rbMovies = new JRadioButton("Movies");
	        rbMovies.setBounds(20, 20, 80, 23);
	        contentPane.add(rbMovies);

	        rbGenres = new JRadioButton("Genre");
	        rbGenres.setBounds(110, 20, 80, 23);
	        contentPane.add(rbGenres);

	        grupoRadio = new ButtonGroup();
	        grupoRadio.add(rbMovies);
	        grupoRadio.add(rbGenres);

	        txtConsulta = new JTextField();
	        txtConsulta.setBounds(20, 50, 450, 25);
	        contentPane.add(txtConsulta);

	        JButton btnSubmit = new JButton("Submit");
	        btnSubmit.setBounds(480, 50, 90, 25);
	        contentPane.add(btnSubmit);

	        JLabel lblFiltro = new JLabel("Filtro:");
	        lblFiltro.setBounds(20, 90, 50, 25);
	        contentPane.add(lblFiltro);

	        txtFiltro = new JTextField();
	        txtFiltro.setBounds(70, 90, 200, 25);
	        contentPane.add(txtFiltro);

	        JScrollPane scrollPane = new JScrollPane();
	        scrollPane.setBounds(20, 130, 680, 220);
	        contentPane.add(scrollPane);

	        tblResultados = new JTable();
	        scrollPane.setViewportView(tblResultados);

	        JButton btnNewGenre = new JButton("New Genre");
	        btnNewGenre.setBounds(20, 370, 120, 30);
	        contentPane.add(btnNewGenre);

	        JButton btnNewMovie = new JButton("New Movie");
	        btnNewMovie.setBounds(160, 370, 120, 30);
	        contentPane.add(btnNewMovie);

	        // --- ACCIONES ---
	        rbMovies.addActionListener(e -> txtConsulta.setText("SELECT * FROM netflix.movie;"));
	        rbGenres.addActionListener(e -> txtConsulta.setText("SELECT * FROM netflix.genre;"));
	        
	        btnSubmit.addActionListener(e -> {
	            tblResultados.setModel(controlador.obtenerModeloTabla(txtConsulta.getText()));
	        });

	        txtFiltro.addKeyListener(new KeyAdapter() {
	            @Override
	            public void keyReleased(KeyEvent e) {
	                String texto = txtFiltro.getText().trim();
	                if (!texto.isEmpty()) {
	                    String sql = "SELECT * FROM netflix.movie WHERE title LIKE '%" + texto + "%';";
	                    tblResultados.setModel(controlador.obtenerModeloTabla(sql));
	                } else {
	                    if (rbMovies.isSelected()) {
	                        tblResultados.setModel(controlador.obtenerModeloTabla("SELECT * FROM netflix.movie;"));
	                    } else {
	                        tblResultados.setModel(controlador.obtenerModeloTabla("SELECT * FROM netflix.genre;"));
	                    }
	                }
	            }
	        });

	        btnNewGenre.addActionListener(e -> {
	            interfaz_filtro dlg = new interfaz_filtro(this);
	            dlg.setLocationRelativeTo(this);
	            dlg.setVisible(true);
	        });

	        btnNewMovie.addActionListener(e -> {
	            interfaz_movie dlg = new interfaz_movie(this);
	            dlg.setLocationRelativeTo(this);
	            dlg.setVisible(true);
	        });

	}

}
