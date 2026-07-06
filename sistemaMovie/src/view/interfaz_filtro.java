package view;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import controller.cinemaController;

public class interfaz_filtro extends JDialog{
	private JTextField txtName;
    private cinemaController controlador = new cinemaController();

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
		public interfaz_filtro(interfaz_consulta parent) {
	        super(parent, "New Genre", true);
	        setBounds(150, 150, 400, 200);
	        getContentPane().setLayout(null);

	        JLabel lblName = new JLabel("Name:");
	        lblName.setBounds(40, 40, 60, 25);
	        getContentPane().add(lblName);

	        txtName = new JTextField();
	        txtName.setBounds(100, 40, 220, 25);
	        getContentPane().add(txtName);

	        JButton btnSave = new JButton("Save");
	        btnSave.setBounds(60, 100, 100, 30);
	        getContentPane().add(btnSave);

	        JButton btnCancel = new JButton("Cancel");
	        btnCancel.setBounds(200, 100, 100, 30);
	        getContentPane().add(btnCancel);

	        btnCancel.addActionListener(e -> dispose());

	        btnSave.addActionListener(e -> {
	            String name = txtName.getText().trim();
	            if (name.isEmpty()) {
	                JOptionPane.showMessageDialog(this, "Por favor, ingresa un nombre.");
	                return;
	            }
	            if (controlador.insertarGenero(name)) {
	                JOptionPane.showMessageDialog(this, "¡Género guardado correctamente!");
	                dispose();
	            } else {
	                JOptionPane.showMessageDialog(this, "Error al guardar el género.");
	            }
	        });
	    }

	}

