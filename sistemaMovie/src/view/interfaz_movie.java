package view;

import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import controller.cinemaController;

public class interfaz_movie extends JDialog {
	private JComboBox<String> cbGenre;
    private JTextField txtTitle;
    private JTextArea txtSummary;
    private JTextField txtYear;
    private JTextField txtDuration;
    private ArrayList<Integer> listaIdsGeneros = new ArrayList<>(); 
    private cinemaController controlador = new cinemaController();

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
		public interfaz_movie(interfaz_consulta parent) {
	        super(parent, "New Movie", true);
	        setBounds(150, 150, 450, 450);
	        getContentPane().setLayout(null);

	        JLabel lblGenre = new JLabel("Genre:");
	        lblGenre.setBounds(40, 20, 80, 25);
	        getContentPane().add(lblGenre);

	        cbGenre = new JComboBox<>();
	        cbGenre.setBounds(130, 20, 220, 25);
	        getContentPane().add(cbGenre);
	        
	        controlador.cargarComboGeneros(cbGenre, listaIdsGeneros);

	        JLabel lblTitle = new JLabel("Title:");
	        lblTitle.setBounds(40, 60, 80, 25);
	        getContentPane().add(lblTitle);

	        txtTitle = new JTextField();
	        txtTitle.setBounds(130, 60, 220, 25);
	        getContentPane().add(txtTitle);

	        JLabel lblSummary = new JLabel("Summary:");
	        lblSummary.setBounds(40, 100, 80, 25);
	        getContentPane().add(lblSummary);

	        txtSummary = new JTextArea();
	        txtSummary.setLineWrap(true);
	        txtSummary.setWrapStyleWord(true);
	        JScrollPane scrollSummary = new JScrollPane(txtSummary);
	        scrollSummary.setBounds(130, 100, 220, 100);
	        getContentPane().add(scrollSummary);

	        JLabel lblYear = new JLabel("Year:");
	        lblYear.setBounds(40, 220, 80, 25);
	        getContentPane().add(lblYear);

	        txtYear = new JTextField();
	        txtYear.setBounds(130, 220, 100, 25);
	        getContentPane().add(txtYear);

	        JLabel lblDuration = new JLabel("Duration:");
	        lblDuration.setBounds(40, 260, 80, 25);
	        getContentPane().add(lblDuration);

	        txtDuration = new JTextField();
	        txtDuration.setBounds(130, 260, 100, 25);
	        getContentPane().add(txtDuration);

	        JButton btnSave = new JButton("Save");
	        btnSave.setBounds(80, 330, 100, 30);
	        getContentPane().add(btnSave);

	        JButton btnCancel = new JButton("Cancel");
	        btnCancel.setBounds(220, 330, 100, 30);
	        getContentPane().add(btnCancel);

	        btnCancel.addActionListener(e -> dispose());

	        btnSave.addActionListener(e -> {
	            if (cbGenre.getSelectedIndex() == -1) return;
	            
	            int idGenre = listaIdsGeneros.get(cbGenre.getSelectedIndex());
	            String title = txtTitle.getText().trim();
	            String summary = txtSummary.getText().trim();
	            String yearStr = txtYear.getText().trim();
	            String durationStr = txtDuration.getText().trim();

	            if (title.isEmpty() || summary.isEmpty() || yearStr.isEmpty() || durationStr.isEmpty()) {
	                JOptionPane.showMessageDialog(this, "Por favor, llena todos los campos.");
	                return;
	            }

	            if (controlador.insertarPelicula(idGenre, title, summary, Integer.parseInt(yearStr), Integer.parseInt(durationStr))) {
	                JOptionPane.showMessageDialog(this, "¡Película guardada correctamente!");
	                dispose();
	            } else {
	                JOptionPane.showMessageDialog(this, "Error al guardar la película.");
	            }
	        });
	    }

}
