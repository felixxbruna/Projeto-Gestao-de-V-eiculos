package TelasSpeed;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JTextField;

import controlleSpeed.FuncaoSpeed;
import modell.BancodeDados1;

import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Toolkit;

public class CadastroColaboradorSpeed {

	JFrame CadastroColaboradorSpeed;
	private JTextField textNomeCompleto;
	private JTextField textEndereço;
	private JTextField textBairro;
	private JTextField textcpf;
	private JTextField textCep;

	BancodeDados1 bd = new BancodeDados1();
	FuncaoSpeed fc = new FuncaoSpeed();
	/**
	 * Launch the application.
	 */

	/**
	 * Create the application.
	 */
	public CadastroColaboradorSpeed() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		CadastroColaboradorSpeed = new JFrame();
		CadastroColaboradorSpeed.setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/LOGO.png")));
		CadastroColaboradorSpeed.setBounds(100, 100, 686, 435);
		CadastroColaboradorSpeed.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		CadastroColaboradorSpeed.getContentPane().setLayout(null);
		
		ImageIcon img_fundo5 =new ImageIcon("C:\\Users\\SENAI - REDE\\eclipse-workspace\\TesteSpeed_up\\bin\\img_fundo5\\79734eb9-49cb-4ad8-aba3-bc2321880e35.jpg");
		Image origim = img_fundo5.getImage();
		Image editar = origim.getScaledInstance(685, 369, Image.SCALE_SMOOTH);
		ImageIcon imgFinal = new ImageIcon(editar);
		
		JLabel lblmig_voltar = new JLabel("");
		lblmig_voltar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				InicioSpeed Is = new InicioSpeed();
                Is.InicioSpeed.setVisible(true);
                CadastroColaboradorSpeed.setVisible(false);
			}
		});
		
		ImageIcon mig_voltar = new ImageIcon(getClass().getResource("/img/back (1) (1).png"));
		Image origim1 = mig_voltar.getImage();
		Image editar1 = origim1.getScaledInstance(15, 15, Image.SCALE_SMOOTH);
		ImageIcon imgFinal2 = new ImageIcon(editar1);
		lblmig_voltar.setIcon(imgFinal2);
		lblmig_voltar.setBounds(10, 11, 27, 19);
		CadastroColaboradorSpeed.getContentPane().add(lblmig_voltar);
		
		JButton btnCancelarCadastro = new JButton("Cancelar cadastro");
		btnCancelarCadastro.setForeground(new Color(0, 74, 173));
		btnCancelarCadastro.setFont(new Font("Segoe UI Black", Font.BOLD, 11));
		btnCancelarCadastro.setBounds(258, 285, 152, 23);
		CadastroColaboradorSpeed.getContentPane().add(btnCancelarCadastro);
		
		JButton btnNewButton = new JButton("Lançar no sistema");
		btnNewButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				   String nome_completo = textNomeCompleto.getText();
		            String endereco = textEndereço.getText();
		            String bairro = textBairro.getText();
		          
		            long cpf = Long.parseLong(textcpf.getText());
		            int cep = Integer.parseInt(textCep.getText());
		           
		            if (bd.CadastrarColaborador(nome_completo ,cpf , endereco, bairro, cep)) {
		                JOptionPane.showMessageDialog(null, "Cadastro efetuado com sucesso!", "Cadastro de Colaborador", JOptionPane.INFORMATION_MESSAGE);
		            } else {
		                JOptionPane.showMessageDialog(null, "Erro no cadastro!", "Cadastro de Veículos", JOptionPane.ERROR_MESSAGE);
		            }

			}
		});
		btnNewButton.setForeground(new Color(0, 74, 173));
		btnNewButton.setFont(new Font("Segoe UI Black", Font.BOLD, 11));
		btnNewButton.setBounds(258, 314, 152, 23);
		CadastroColaboradorSpeed.getContentPane().add(btnNewButton);
		
		textCep = new JTextField();
		textCep.setColumns(10);
		textCep.setBounds(523, 170, 112, 20);
		CadastroColaboradorSpeed.getContentPane().add(textCep);
		
		JLabel lblCeP = new JLabel("CEP");
		lblCeP.setForeground(Color.WHITE);
		lblCeP.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblCeP.setBounds(599, 152, 36, 14);
		CadastroColaboradorSpeed.getContentPane().add(lblCeP);
		
		textcpf = new JTextField();
		textcpf.setColumns(10);
		textcpf.setBounds(523, 102, 112, 20);
		CadastroColaboradorSpeed.getContentPane().add(textcpf);
		
		JLabel lblCpf = new JLabel("CPF");
		lblCpf.setForeground(Color.WHITE);
		lblCpf.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblCpf.setBounds(599, 78, 36, 14);
		CadastroColaboradorSpeed.getContentPane().add(lblCpf);
		
		textBairro = new JTextField();
		textBairro.setColumns(10);
		textBairro.setBounds(258, 232, 183, 20);
		CadastroColaboradorSpeed.getContentPane().add(textBairro);
		
		JLabel lblBairro = new JLabel("Bairro");
		lblBairro.setForeground(Color.WHITE);
		lblBairro.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblBairro.setBounds(258, 211, 118, 20);
		CadastroColaboradorSpeed.getContentPane().add(lblBairro);
		
		textEndereço = new JTextField();
		textEndereço.setColumns(10);
		textEndereço.setBounds(258, 170, 183, 20);
		CadastroColaboradorSpeed.getContentPane().add(textEndereço);
		
		JLabel lblEndereço = new JLabel("Endereço");
		lblEndereço.setForeground(Color.WHITE);
		lblEndereço.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblEndereço.setBounds(258, 145, 118, 20);
		CadastroColaboradorSpeed.getContentPane().add(lblEndereço);
		
		textNomeCompleto = new JTextField();
		textNomeCompleto.setBounds(258, 102, 183, 20);
		CadastroColaboradorSpeed.getContentPane().add(textNomeCompleto);
		textNomeCompleto.setColumns(10);
		
		JLabel lblNomeCompleto = new JLabel("Nome Completo");
		lblNomeCompleto.setForeground(new Color(255, 255, 255));
		lblNomeCompleto.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblNomeCompleto.setBounds(258, 77, 112, 14);
		CadastroColaboradorSpeed.getContentPane().add(lblNomeCompleto);
		
		JLabel lblCadastroDeColaborador = new JLabel("Cadastro de colaborador");
		lblCadastroDeColaborador.setForeground(new Color(0, 74, 173));
		lblCadastroDeColaborador.setFont(new Font("Segoe UI Black", Font.BOLD, 23));
		lblCadastroDeColaborador.setBounds(291, 0, 329, 35);
		CadastroColaboradorSpeed.getContentPane().add(lblCadastroDeColaborador);
		
		JLabel lblConfigurao = new JLabel("   Configurações");
		lblConfigurao.setForeground(Color.WHITE);
		lblConfigurao.setFont(new Font("Segoe UI Black", Font.BOLD, 19));
		lblConfigurao.setBounds(20, 1, 160, 35);
		CadastroColaboradorSpeed.getContentPane().add(lblConfigurao);
		
		JLabel lblHistorico = new JLabel("Histórico de Vendas");
		lblHistorico.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				TelaHistoricoVendas Th = new 	TelaHistoricoVendas();
				 CadastroColaboradorSpeed.setVisible(false);
				
			}
		});
		lblHistorico.setForeground(Color.WHITE);
		lblHistorico.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
		lblHistorico.setBounds(31, 200, 147, 17);
		CadastroColaboradorSpeed.getContentPane().add(lblHistorico);
		
		JLabel lblListaVeiculos = new JLabel(" Lista de colaboradores");
		lblListaVeiculos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
			ListadeColaborador Lc = new ListadeColaborador();
			Lc.ListadeColaborador.setVisible(true);
			CadastroColaboradorSpeed.setVisible(false);
			}
		});
		lblListaVeiculos.setForeground(Color.WHITE);
		lblListaVeiculos.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
		lblListaVeiculos.setBounds(31, 151, 172, 28);
		CadastroColaboradorSpeed.getContentPane().add(lblListaVeiculos);
		
		JLabel lblCadastrarColaborador = new JLabel("Cadastrar Colaborador");
		lblCadastrarColaborador.setFont(new Font("Segoe UI Black", Font.BOLD, 11));
		lblCadastrarColaborador.setForeground(new Color(255, 255, 255));
		lblCadastrarColaborador.setBounds(35, 104, 143, 36);
		CadastroColaboradorSpeed.getContentPane().add(lblCadastrarColaborador);
		
		JLabel lblimgfundo = new JLabel("");
		ImageIcon imgfundo = new ImageIcon(getClass().getResource("/img/Tela.jpeg"));
		Image orig = imgfundo.getImage();
		Image edit1 = orig.getScaledInstance(686, 398, Image.SCALE_SMOOTH);
		ImageIcon imgFinal1 = new ImageIcon(edit1);
		lblimgfundo.setIcon(imgFinal1);
		lblimgfundo.setBounds(0, 0, 686, 398);
		CadastroColaboradorSpeed.getContentPane().add(lblimgfundo);
		
		
	
	}
}
