package br.edu.fatecpg.Formulario.view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TelaMedia extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txt_prova;
	private JTextField txt_trab;
	private JTextField txt_apres;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaMedia frame = new TelaMedia();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public TelaMedia() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txt_prova = new JTextField();
		txt_prova.setBounds(237, 40, 114, 19);
		contentPane.add(txt_prova);
		txt_prova.setColumns(10);
		
		txt_trab = new JTextField();
		txt_trab.setBounds(237, 71, 114, 19);
		contentPane.add(txt_trab);
		txt_trab.setColumns(10);
		
		txt_apres = new JTextField();
		txt_apres.setBounds(237, 102, 114, 19);
		contentPane.add(txt_apres);
		txt_apres.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Nota Prova");
		lblNewLabel.setBounds(51, 42, 99, 15);
		contentPane.add(lblNewLabel);
		
		JLabel lblNotaTrabalho = new JLabel("Nota trabalho");
		lblNotaTrabalho.setBounds(51, 73, 99, 15);
		contentPane.add(lblNotaTrabalho);
		
		JLabel lblNotaApresentao = new JLabel("Nota Apresentação");
		lblNotaApresentao.setBounds(51, 104, 162, 15);
		contentPane.add(lblNotaApresentao);
		
		JLabel lbl_media = new JLabel("A média é:");
		lbl_media.setBounds(131, 195, 162, 15);
		contentPane.add(lbl_media);
		
		JButton btn_calcular = new JButton("Calcular");
		btn_calcular.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double prova = Double.parseDouble(txt_prova.getText());
				double trab = Double.parseDouble(txt_trab.getText());
				double apres = Double.parseDouble(txt_apres.getText());
				double media = Math.round((prova+trab+apres)/3);
				lbl_media.setText("A média é " + media);
				
				if(media>=6) {
					JOptionPane.showMessageDialog(btn_calcular, "Aprovado!");
				}else {
					JOptionPane.showMessageDialog(btn_calcular, "Reprovado!");
				}
			}
		});
		btn_calcular.setBounds(131, 145, 117, 25);
		contentPane.add(btn_calcular);
	}

}
