package TelasSpeed;

import java.awt.Color;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class EditarVeiculos {

	JFrame EditarVeiculos;
	private JFrame EditarVeiculos_1;

	/**
	 * Launch the application.
	 */
	
	/**
	 * Create the application.
	 */
	public EditarVeiculos() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		
		

		EditarVeiculos_1 = new JFrame();
		EditarVeiculos_1.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\SENAI - REDE\\eclipse-workspace\\TesteSpeed_up\\src\\img\\LOGO.png"));
		EditarVeiculos_1.getContentPane().setBackground(new Color(192, 192, 192));
		EditarVeiculos_1.setBounds(100, 100, 702, 406);
		EditarVeiculos_1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		EditarVeiculos_1.getContentPane().setLayout(null);
		EditarVeiculos_1.setVisible(true);
		
		JLabel lblmig_voltar = new JLabel("");
		lblmig_voltar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				InicioSpeed Is = new InicioSpeed();
                Is.InicioSpeed.setVisible(true);
                EditarVeiculos_1.setVisible(false);
			}
		});
		
		ImageIcon mig_voltar = new ImageIcon(getClass().getResource("/img/back (1) (1).png"));
		Image origim1 = mig_voltar.getImage();
		Image editar1 = origim1.getScaledInstance(15, 15, Image.SCALE_SMOOTH);
		ImageIcon imgFinal1 = new ImageIcon(editar1);
		lblmig_voltar.setIcon(imgFinal1);
		lblmig_voltar.setBounds(29, 11, 27, 19);
		EditarVeiculos_1.getContentPane().add(lblmig_voltar);
		

		JLabel lblCadastrodeVeiculos = new JLabel("Editar Veículos");
		lblCadastrodeVeiculos.setBackground(new Color(0, 79, 173));
		lblCadastrodeVeiculos.setForeground(new Color(0, 79, 173));
		lblCadastrodeVeiculos.setFont(new Font("Segoe UI Black", Font.BOLD, 23));
		lblCadastrodeVeiculos.setBounds(330, 0, 178, 37);
		EditarVeiculos_1.getContentPane().add(lblCadastrodeVeiculos);

		JLabel lblMarca = new JLabel("Marca");
		lblMarca.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblMarca.setForeground(new Color(255, 255, 255));
		lblMarca.setBackground(new Color(255, 255, 255));
		lblMarca.setBounds(217, 52, 46, 15);
		EditarVeiculos_1.getContentPane().add(lblMarca);

		JLabel lblQuilometragem = new JLabel("Quilometragem");
		lblQuilometragem.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblQuilometragem.setForeground(new Color(255, 255, 255));
		lblQuilometragem.setBounds(333, 52, 103, 14);
		EditarVeiculos_1.getContentPane().add(lblQuilometragem);

		JLabel lblRanavam = new JLabel("Código Ranavam");
		lblRanavam.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblRanavam.setForeground(new Color(255, 255, 255));
		lblRanavam.setBounds(503, 52, 118, 14);
		EditarVeiculos_1.getContentPane().add(lblRanavam);

		JLabel lblNewLabel_1 = new JLabel("Ano de Fabricação");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblNewLabel_1.setBounds(333, 111, 128, 14);
		EditarVeiculos_1.getContentPane().add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Chassi");
		lblNewLabel_2.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setBounds(503, 111, 46, 14);
		EditarVeiculos_1.getContentPane().add(lblNewLabel_2);

		JLabel lblCor = new JLabel("Cor");
		lblCor.setForeground(new Color(255, 255, 255));
		lblCor.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblCor.setBounds(217, 111, 46, 14);
		EditarVeiculos_1.getContentPane().add(lblCor);

		JLabel lblCidade = new JLabel("Cidade");
		lblCidade.setForeground(new Color(255, 255, 255));
		lblCidade.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblCidade.setBounds(330, 164, 46, 14);
		EditarVeiculos_1.getContentPane().add(lblCidade);

		JLabel lblCrv = new JLabel("Crv");
		lblCrv.setForeground(Color.WHITE);
		lblCrv.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblCrv.setBounds(503, 165, 46, 13);
		EditarVeiculos_1.getContentPane().add(lblCrv);

		JLabel lblModelo = new JLabel("Modelo");
		lblModelo.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblModelo.setForeground(new Color(255, 255, 255));
		lblModelo.setBounds(220, 164, 83, 14);
		EditarVeiculos_1.getContentPane().add(lblModelo);

		JLabel lblPlaca = new JLabel("Placa");
		lblPlaca.setForeground(new Color(255, 255, 255));
		lblPlaca.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblPlaca.setBounds(330, 224, 46, 14);
		EditarVeiculos_1.getContentPane().add(lblPlaca);

		JLabel lblUF = new JLabel("UF");
		lblUF.setForeground(new Color(255, 255, 255));
		lblUF.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblUF.setBounds(333, 277, 18, 18);
		EditarVeiculos_1.getContentPane().add(lblUF);

		JLabel lblCombustivel = new JLabel("Combustivel");
		lblCombustivel.setForeground(new Color(255, 255, 255));
		lblCombustivel.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblCombustivel.setBounds(217, 224, 83, 14);
		EditarVeiculos_1.getContentPane().add(lblCombustivel);

		JLabel lblPreco = new JLabel("Preço");
		lblPreco.setForeground(new Color(255, 255, 255));
		lblPreco.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblPreco.setBounds(217, 279, 46, 14);
		EditarVeiculos_1.getContentPane().add(lblPreco);

		JButton btnLançaSistema = new JButton("Lançar no\r\n Sistema");
		btnLançaSistema.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
             //adicionar o codigo
			}
		});
		btnLançaSistema.setForeground(new Color(47, 47, 255));
		btnLançaSistema.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		btnLançaSistema.setBounds(486, 244, 160, 27);
		EditarVeiculos_1.getContentPane().add(btnLançaSistema);

		JButton btnCancelarCadastro = new JButton("Cancelar Cadastro");
		btnCancelarCadastro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//adicionar o codigo
			}
		});
		btnCancelarCadastro.setForeground(new Color(47, 47, 255));
		btnCancelarCadastro.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		btnCancelarCadastro.setBounds(486, 279, 160, 27);
		EditarVeiculos_1.getContentPane().add(btnCancelarCadastro);

		JLabel lblLogo = new JLabel("Logo");
		lblLogo.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblLogo.setForeground(new Color(255, 255, 255));
		lblLogo.setBounds(730, 250, 46, 14);
		EditarVeiculos_1.getContentPane().add(lblLogo);

		JTextField textMarca = new JTextField();
		textMarca.setBounds(217, 77, 86, 20);
		EditarVeiculos_1.getContentPane().add(textMarca);
		textMarca.setColumns(10);

		JTextField textQuilometragem = new JTextField();
		textQuilometragem.setColumns(10);
		textQuilometragem.setBounds(331, 77, 130, 20);
		EditarVeiculos_1.getContentPane().add(textQuilometragem);

		JTextField textCodigo = new JTextField();
		textCodigo.setColumns(10);
		textCodigo.setBounds(503, 77, 118, 20);
		EditarVeiculos_1.getContentPane().add(textCodigo);

		JTextField textCor = new JTextField();
		textCor.setColumns(10);
		textCor.setBounds(217, 136, 86, 20);
		EditarVeiculos_1.getContentPane().add(textCor);

		JTextField textModelo = new JTextField();
		textModelo.setColumns(10);
		textModelo.setBounds(217, 189, 86, 20);
		EditarVeiculos_1.getContentPane().add(textModelo);

		JTextField textCombustivel = new JTextField();
		textCombustivel.setColumns(10);
		textCombustivel.setBounds(217, 249, 86, 20);
		EditarVeiculos_1.getContentPane().add(textCombustivel);

		JTextField textAnodeFabricação = new JTextField();
		textAnodeFabricação.setColumns(10);
		textAnodeFabricação.setBounds(329, 136, 132, 20);
		EditarVeiculos_1.getContentPane().add(textAnodeFabricação);

		JTextField textCidade = new JTextField();
		textCidade.setColumns(10);
		textCidade.setBounds(329, 189, 132, 20);
		EditarVeiculos_1.getContentPane().add(textCidade);

		JTextField textPlaca = new JTextField();
		textPlaca.setColumns(10);
		textPlaca.setBounds(329, 249, 132, 20);
		EditarVeiculos_1.getContentPane().add(textPlaca);

		JTextField textPreco = new JTextField();
		textPreco.setColumns(10);
		textPreco.setBounds(217, 299, 67, 20);
		EditarVeiculos_1.getContentPane().add(textPreco);

		JTextField textUF = new JTextField();
		textUF.setColumns(10);
		textUF.setBounds(330, 299, 49, 20);
		EditarVeiculos_1.getContentPane().add(textUF);

		JTextField textChassi = new JTextField();
		textChassi.setColumns(10);
		textChassi.setBounds(503, 136, 118, 20);
		EditarVeiculos_1.getContentPane().add(textChassi);

		JTextField textCRV = new JTextField();
		textCRV.setColumns(10);
		textCRV.setBounds(503, 189, 118, 20);
		EditarVeiculos_1.getContentPane().add(textCRV);

		JLabel lblVoltar = new JLabel("");
	


		// botão cadastro de veiculo
		JLabel lblNewLabel_5 = new JLabel("Cadastrar novo veículo");
		lblNewLabel_5.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				CadastrodeVeiculos Cv = new CadastrodeVeiculos();
				Cv.CadastrodeVeiculos.setVisible(true);
				EditarVeiculos_1.setVisible(false); 
			}
		});
		lblNewLabel_5.setForeground(new Color(255, 255, 255));
		lblNewLabel_5.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
		lblNewLabel_5.setBounds(32, 89, 148, 14);
		EditarVeiculos_1.getContentPane().add(lblNewLabel_5);

		// Ver Lista de veiculos
		JLabel lblVer_Lista_de_veiculos = new JLabel("Ver Lista de veiculos");
		lblVer_Lista_de_veiculos.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent e) {
				ListaVeiculoSpeed Ls = new ListaVeiculoSpeed(); 
				Ls.ListaVeiculoSpeed.setVisible(true);
				EditarVeiculos_1.setVisible(false); 
							}
		});
		lblVer_Lista_de_veiculos.setForeground(Color.WHITE);
		lblVer_Lista_de_veiculos.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
		lblVer_Lista_de_veiculos.setBounds(32, 149, 123, 17);
		EditarVeiculos_1.getContentPane().add(lblVer_Lista_de_veiculos);

		// Comunicar Venda
		JLabel lblComunicar_Venda = new JLabel("Comunicar Venda");
		lblComunicar_Venda.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				VendaVeiculoSpeed vs = new VendaVeiculoSpeed(); 
				vs.VendaVeiculoSpeed.setVisible(true);
				EditarVeiculos_1.setVisible(false); 			}
		});
		lblComunicar_Venda.setForeground(Color.WHITE);
		lblComunicar_Venda.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
		lblComunicar_Venda.setBounds(32, 209, 148, 14);
		EditarVeiculos_1.getContentPane().add(lblComunicar_Venda);

		// Editar veiculos
		JLabel lblEditar_Veiculos = new JLabel("Editar Veículos");
		lblEditar_Veiculos.setForeground(Color.WHITE);
		lblEditar_Veiculos.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
		lblEditar_Veiculos.setBounds(32, 267, 148, 14);
		EditarVeiculos_1.getContentPane().add(lblEditar_Veiculos);


		// speed_up
		JLabel lblNewLabel = new JLabel("Speed-Up");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("Segoe UI Black", Font.BOLD, 19));
		lblNewLabel.setBounds(51, 0, 96, 32);
		EditarVeiculos_1.getContentPane().add(lblNewLabel);
		
		JLabel lblimgfundo = new JLabel("");
		ImageIcon imgfundo = new ImageIcon(getClass().getResource("/img/fundoPadrão_685x369.jpeg"));
		Image origim = imgfundo.getImage();
		Image editar = origim.getScaledInstance(689, 369, Image.SCALE_SMOOTH);
		ImageIcon imgfinal = new ImageIcon(editar);
		lblimgfundo.setIcon(imgfinal);
		lblimgfundo.setBounds(0, 0, 686, 367);
		EditarVeiculos_1.getContentPane().add(lblimgfundo);
		
		
		
		
	
	}

}
