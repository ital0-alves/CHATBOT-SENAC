package br.com.iasenacaldeota;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import java.awt.Font;

public class telalogan {

	private JFrame frame;
	private JTextField textLoguin;
	private JPasswordField txtSenha;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					telalogan window = new telalogan();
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
	public telalogan() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 467, 344);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		textLoguin = new JTextField();
		textLoguin.setBounds(113, 84, 120, 23);
		frame.getContentPane().add(textLoguin);
		textLoguin.setColumns(10);
		textLoguin.setBorder(BorderFactory.createLineBorder(Color.white));
		
		txtSenha = new JPasswordField();
		txtSenha.setEchoChar('*');
		txtSenha.setBounds(115, 148, 120, 23);
		frame.getContentPane().add(txtSenha);
		txtSenha.setBorder(BorderFactory.createLineBorder(Color.white));
		
		
		JCheckBox checkSenha = new JCheckBox("Mostra senha");
		checkSenha.setForeground(new Color(255, 255, 255));
		checkSenha.setOpaque(false);
		checkSenha.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(checkSenha.isSelected()) {
					txtSenha.setEchoChar((char)0);
				}else {
					txtSenha.setEchoChar('*');
					
				}
			}
		});
		checkSenha.setBounds(241, 149, 104, 20);
		frame.getContentPane().add(checkSenha);
		
		JButton btnLoguin = new JButton("LOGIN");
		btnLoguin.setFont(new Font("Arial Black", Font.PLAIN, 12));
		btnLoguin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String user = textLoguin.getText();
				String senha = txtSenha.getText();
				bancodedados banc = new bancodedados ();
				banc.conectar();
				if(banc.estaConectado()) {
					if(banc.validarusuario(user,senha)) {
						telachat tel = new telachat();
								tel.visivel();
								frame.dispose();
					}else {
						JOptionPane.showMessageDialog(null, "usuario ou senha invalida", "aviso",-1);
					}
					
				}
			}
		});
		btnLoguin.setBounds(115, 195, 118, 23);
		frame.getContentPane().add(btnLoguin);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\Aluno\\Downloads\\Desktop - 1.png"));
		lblNewLabel.setBounds(0, 0, 460, 313);
		frame.getContentPane().add(lblNewLabel);
	}
}
