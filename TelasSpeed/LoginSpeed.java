package TelasSpeed;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import controlleSpeed.FuncaoSpeed;
import modell.BancodeDados1;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ImageIcon;

public class LoginSpeed {

	private JFrame LoginSpeed;
	private JTextField txtusuario;
	private JTextField txtsenha;
	
	BancodeDados1 bd = new BancodeDados1();
	/**
	 * Launch the application.
	 */


	/**
	 * Create the application.
	 */
	public LoginSpeed() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		LoginSpeed = new JFrame();
		LoginSpeed.setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/LOGO.png")));
		LoginSpeed.getContentPane().setBackground(new Color(192, 192, 192));
		LoginSpeed.setBounds(100, 100, 615, 369);
		LoginSpeed.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		LoginSpeed.setVisible(true);
		LoginSpeed.getContentPane().setLayout(null);
		
		
		JLabel lbltituloLogin = new JLabel("Login");
		lbltituloLogin.setBounds(286, 47, 78, 28);
		lbltituloLogin.setForeground(new Color(255, 255, 255));
		lbltituloLogin.setFont(new Font("Segoe UI Black", Font.BOLD, 20));
		LoginSpeed.getContentPane().add(lbltituloLogin);
		
		txtusuario = new JTextField();
		txtusuario.setBounds(239, 122, 196, 20);
		txtusuario.setColumns(10);
		LoginSpeed.getContentPane().add(txtusuario);
		
		JLabel lblUsuario = new JLabel("Usuário:");
		lblUsuario.setBounds(169, 124, 131, 14);
		lblUsuario.setBackground(new Color(240, 240, 240));
		lblUsuario.setForeground(new Color(255, 255, 255));
		lblUsuario.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		LoginSpeed.getContentPane().add(lblUsuario);
		
		txtsenha = new JPasswordField();
		txtsenha.setBounds(239, 175, 196, 20);
		txtsenha.setColumns(10);
		LoginSpeed.getContentPane().add(txtsenha);
		
		JLabel lblSenha = new JLabel("Senha:");
		lblSenha.setBounds(185, 177, 115, 14);
		lblSenha.setForeground(new Color(255, 255, 255));
		lblSenha.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		LoginSpeed.getContentPane().add(lblSenha);
		
		FuncaoSpeed fs = new FuncaoSpeed();
		JButton btnLogar = new JButton("Entrar");
		btnLogar.setBounds(293, 239, 89, 30);
		btnLogar.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
				String usuario, senha;
				usuario = txtusuario.getText();
				senha = txtsenha.getText();
				if (bd.validarLogin(usuario, senha)) {
					JOptionPane.showMessageDialog(null, "Acesso autorizado!", "Login", JOptionPane.INFORMATION_MESSAGE);
					InicioSpeed in = new InicioSpeed();
					in.InicioSpeed.setVisible(true);
					LoginSpeed.setVisible(false);
					
				} else if (fs.verificar_login(usuario, senha)) {
					JOptionPane.showMessageDialog(null, "Os campos estão vazio!", "Login", JOptionPane.WARNING_MESSAGE);
				
				} else {
					JOptionPane.showMessageDialog(null, "Credenciais Incorretas!", "ERRO", JOptionPane.ERROR_MESSAGE);
				}
			}
			
		});
		btnLogar.setBackground(new Color(240, 240, 240));
		btnLogar.setForeground(new Color(47, 47, 255));
		btnLogar.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		LoginSpeed.getContentPane().add(btnLogar);
		
		JLabel lblimg_fundo = new JLabel("");
		ImageIcon img_fundo = new ImageIcon(getClass().getResource("/img/ProjetoSpeed-UP-.png"));
		Image origim = img_fundo.getImage();
		Image editar = origim.getScaledInstance(685, 369, Image.SCALE_SMOOTH);
		ImageIcon imgfinal = new ImageIcon(editar);
		lblimg_fundo.setBounds(-12, 0, 685, 369);
		lblimg_fundo.setIcon(imgfinal);
		LoginSpeed.getContentPane().add(lblimg_fundo);
		
		
	

}	
}
