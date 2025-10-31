package br.edu.fatecpg.Formulario.view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.RowSpec;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Rectangle;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JTextField txt_nome;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main frame = new Main();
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
	public Main() {
		setBounds(new Rectangle(52, 27, 700, 700));
		getContentPane().setSize(new Dimension(500, 500));
		setSize(new Dimension(698, 380));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(null);
		
		txt_nome = new JTextField();
		txt_nome.setBounds(134, 52, 114, 32);
		getContentPane().add(txt_nome);
		txt_nome.setColumns(10);
		

		JLabel lbl_saudacao = new JLabel("Olá");
		lbl_saudacao.setBounds(134, 151, 201, 38);
		getContentPane().add(lbl_saudacao);
		
		JButton btn_enviar = new JButton("Enviar");
		btn_enviar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) { //saber se o botão foi clicado
				String nome = txt_nome.getText();
				lbl_saudacao.setText("Bem-vindo "+ nome);
				
			}
		});
		btn_enviar.setBounds(131, 102, 117, 25);
		getContentPane().add(btn_enviar);
		
	}
}
