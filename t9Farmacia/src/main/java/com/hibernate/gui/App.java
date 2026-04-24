package com.hibernate.gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import com.hibernate.dao.StockDAO;
import com.hibernate.dao.MedicamentoDAO;
import com.hibernate.model.Medicamento;
import com.hibernate.model.Stock;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JCheckBox;

public class App {

	private JFrame frame;
	private JTextField textField;
	private JTextField textNombre;
	private JTextField textCaducidad;
	private JTable table;

	StockDAO rt = new StockDAO();
	MedicamentoDAO sd = new MedicamentoDAO();

	private JTable tableStock;

	private void mostrarTablaMed() {
		DefaultTableModel model = new DefaultTableModel();
		model.addColumn("ID");
		model.addColumn("Nombre");
		model.addColumn("Formato");
		model.addColumn("Caducidad");
		model.addColumn("Stock");

		try {

			List<Medicamento> ls = sd.selectAllMedicamento();
			;

			for (int i = 0; i < ls.size(); i++) {
				Object[] row = new Object[5];

				row[0] = ls.get(i).getId();
				row[1] = ls.get(i).getNombre();
				row[2] = ls.get(i).getFormato();
				row[3] = ls.get(i).getCaducidad();
				row[4] = ls.get(i).getStock();

				model.addRow(row);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(null, ex.getMessage());
		}
		table.setModel(model);
	}

	private void mostrarTablaStock() {
	    DefaultTableModel model = new DefaultTableModel();
	    model.addColumn("ID Agotado");

	    try {
	        List<Stock> lista = rt.selectAllStock(); // rt es tu StockDAO
	        for (Stock s : lista) {
	            Object[] row = new Object[1];
	            row[0] = s.getId();
	            model.addRow(row);
	        }
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	    tableStock.setModel(model);
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					App window = new App();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public App() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		
	
		frame = new JFrame();
		frame.setBounds(100, 100, 944, 522);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setBounds(146, 217, 235, 22);
		frame.getContentPane().add(comboBox);
		comboBox.addItem("pastillas");
		comboBox.addItem("jarabe");
		comboBox.addItem("pomada");

		
		JCheckBox chckbx = new JCheckBox("Stock");
		chckbx.setBounds(156, 267, 97, 23);
		frame.getContentPane().add(chckbx);

		JLabel lblId = new JLabel("ID:");
		lblId.setBounds(38, 158, 60, 17);
		frame.getContentPane().add(lblId);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(38, 187, 60, 17);
		frame.getContentPane().add(lblNombre);

		JLabel lblEdad = new JLabel("Caducidad");
		lblEdad.setBounds(38, 243, 124, 17);
		frame.getContentPane().add(lblEdad);

		textField = new JTextField();
		textField.setEditable(false);
		textField.setBounds(146, 156, 114, 21);
		frame.getContentPane().add(textField);
		textField.setColumns(10);

		textNombre = new JTextField();
		textNombre.setBounds(146, 185, 235, 21);
		frame.getContentPane().add(textNombre);
		textNombre.setColumns(10);

		textCaducidad = new JTextField();
		textCaducidad.setBounds(146, 241, 235, 21);
		frame.getContentPane().add(textCaducidad);
		textCaducidad.setColumns(10);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(38, 12, 419, 137);
		frame.getContentPane().add(scrollPane);

		// PARA CLICKAR Y QUE SE TE PONGA EN EL TEXTO
		table = new JTable();
		scrollPane.setViewportView(table);
		table.addMouseListener(new MouseAdapter() {

			public void mouseClicked(MouseEvent e) {
				int index = table.getSelectedRow();
				TableModel model = table.getModel();
				
				textField.setText(model.getValueAt(index, 0).toString());
				textNombre.setText(model.getValueAt(index, 1).toString());
				comboBox.setSelectedItem(model.getValueAt(index, 2).toString());
				textCaducidad.setText(model.getValueAt(index, 3).toString());

			}
		});
		JButton btnAñadir = new JButton("Añadir");
		btnAñadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				String nombre = textNombre.getText();
				int formato = comboBox.getSelectedIndex()+1;
				if (!textCaducidad.getText()
						.matches("^(ENE|FEB|MAR|ABR|MAY|JUN|JUL|AGO|SEP|OCT|NOV|DIC)(27|28|29)$")) {
					JOptionPane.showMessageDialog(null, "Caducidad NO válida");
				} else {
				String caducidad = textCaducidad.getText();
				boolean stock= chckbx.isSelected();

				JOptionPane.showMessageDialog(null, "Medicamento creado");
				Medicamento med = new Medicamento(nombre, formato, caducidad, stock);
				sd.insertMedicamento(med);
				mostrarTablaMed();
				mostrarTablaStock();
				}
			}
		});
		btnAñadir.setBounds(42, 345, 105, 27);
		frame.getContentPane().add(btnAñadir);

		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int idBorrar = Integer.parseInt(textField.getText());

				sd.deleteMedicamento(idBorrar);
				mostrarTablaMed();
				mostrarTablaStock();

				JOptionPane.showMessageDialog(null, "Medicamento borrado");
			}
		});
		btnBorrar.setBounds(150, 345, 105, 27);
		frame.getContentPane().add(btnBorrar);

		JButton btnAct = new JButton("Actualizar");
		btnAct.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int idAct = Integer.parseInt(textField.getText());
				String nombre = textNombre.getText();
				int formato = comboBox.getSelectedIndex()+1;
				String caducidad = textCaducidad.getText();
				boolean stock= chckbx.isSelected();

				Medicamento a = sd.selectMedicamentoById(idAct);
				if (a != null) {
					a.setNombre(nombre);
					a.setFormato(formato);
					a.setCaducidad(caducidad);
					a.setStock(stock);
					sd.updateMedicamento(a);
					JOptionPane.showMessageDialog(null, "Medicamento actualizado");
				} else {
					System.out.println("Medicamento no encontrado");
				}
				mostrarTablaMed();
				mostrarTablaStock();


			}
		});
		btnAct.setBounds(265, 345, 105, 27);
		frame.getContentPane().add(btnAct);

		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(536, 12, 213, 137);
		frame.getContentPane().add(scrollPane_1);

		tableStock = new JTable();
		scrollPane_1.setViewportView(tableStock);
		tableStock.addMouseListener(new MouseAdapter() {

		
		});
		
		mostrarTablaMed();
		mostrarTablaStock();
	}
}
