package br.edu.fatecpg.Formulario.view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Cliente extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txt_nome;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Cliente frame = new Cliente();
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
	public Cliente() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 654, 474);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblCadastro = new JLabel("Cadastro");
		lblCadastro.setFont(new Font("Dialog", Font.BOLD, 15));
		lblCadastro.setBounds(266, 28, 117, 15);
		contentPane.add(lblCadastro);
		
		JLabel lblNome = new JLabel("Nome");
		lblNome.setBounds(132, 109, 70, 15);
		contentPane.add(lblNome);
		
		JLabel lblIdade = new JLabel("Idade");
		lblIdade.setBounds(132, 174, 70, 15);
		contentPane.add(lblIdade);
		
		txt_nome = new JTextField();
		txt_nome.setBounds(220, 98, 265, 38);
		contentPane.add(txt_nome);
		txt_nome.setColumns(10);
		
		JSpinner spin_idade = new JSpinner();
		spin_idade.setBounds(220, 163, 71, 38);
		contentPane.add(spin_idade);
		
		JRadioButton rdbtnF = new JRadioButton("Feminino");
		rdbtnF.setBounds(216, 234, 100, 23);
		contentPane.add(rdbtnF);
		
		JLabel lblSexo = new JLabel("Sexo");
		lblSexo.setBounds(132, 238, 70, 15);
		contentPane.add(lblSexo);
		
		JRadioButton rdbtnMasc = new JRadioButton("Masculino");
		rdbtnMasc.setBounds(318, 234, 149, 23);
		contentPane.add(rdbtnMasc);
		
		JLabel lblInfo = new JLabel("Resumo das informações");
		lblInfo.setBounds(211, 319, 314, 100);
		contentPane.add(lblInfo);
		
		JButton btnEnviar = new JButton("Enviar");
		btnEnviar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nome = txt_nome.getText();
				int idade = (Integer)spin_idade.getValue();
				
				ButtonGroup sexo = new ButtonGroup();
				sexo.add(rdbtnMasc);
				sexo.add(rdbtnF);
			
			     String valor = rdbtnMasc.isSelected()? "Masculino" : "Feminino";
				if(txt_nome !=null && spin_idade !=null && sexo!=null) {
					lblInfo.setText("Nome: "+ nome + "\n "+ "Idade: " + "\n" + idade + "Sexo: "+ valor);
				}else {
					JOptionPane.showMessageDialog(btnEnviar, "Preencha todos os campos!");
				}
				
				
				
				
			}
		});
		btnEnviar.setBounds(237, 282, 117, 25);
		contentPane.add(btnEnviar);
	}
}
