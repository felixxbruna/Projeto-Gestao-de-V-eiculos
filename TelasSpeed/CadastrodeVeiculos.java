package TelasSpeed;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;

import controlleSpeed.FuncaoSpeed;
import modell.BancodeDados1;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CadastrodeVeiculos {

	JFrame CadastrodeVeiculos;
	private JTextField textMarca;
	private JTextField textQuilometragem;
	private JTextField textCodigo;
	private JTextField textCor;
	private JTextField textModelo;
	private JTextField textCombustivel;
	private JTextField textAnodeFabricação;
	private JTextField textCidade;
	private JTextField textPreco;
	private JTextField textPlaca;
	private JTextField textUF;
	private JTextField textChassi;
	
	
	BancodeDados1 bd = new BancodeDados1();
	FuncaoSpeed fc = new FuncaoSpeed();

	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the application.
	 */
	public CadastrodeVeiculos() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {

		CadastrodeVeiculos = new JFrame();
		CadastrodeVeiculos.setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/LOGO.png")));
		CadastrodeVeiculos.getContentPane().setBackground(new Color(192, 192, 192));
		CadastrodeVeiculos.setBounds(100, 100, 720, 439);
		CadastrodeVeiculos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		CadastrodeVeiculos.getContentPane().setLayout(null);
		
		JLabel lblmig_voltar = new JLabel("");
		lblmig_voltar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				InicioSpeed Is = new InicioSpeed();
                Is.InicioSpeed.setVisible(true);
                CadastrodeVeiculos.setVisible(false);
			}
		});
		
		ImageIcon mig_voltar = new ImageIcon(getClass().getResource("/img/back (1) (1).png"));
		Image origim1 = mig_voltar.getImage();
		Image editar1 = origim1.getScaledInstance(15, 15, Image.SCALE_SMOOTH);
		ImageIcon imgFinal1 = new ImageIcon(editar1);
		lblmig_voltar.setIcon(imgFinal1);
		lblmig_voltar.setBounds(29, 11, 27, 19);
		CadastrodeVeiculos.getContentPane().add(lblmig_voltar);
		

		

		JLabel lblCadastrodeVeiculos = new JLabel("Cadastro de Veiculos");
		lblCadastrodeVeiculos.setBackground(new Color(0, 79, 173));
		lblCadastrodeVeiculos.setForeground(new Color(0, 79, 173));
		lblCadastrodeVeiculos.setFont(new Font("Segoe UI Black", Font.BOLD, 23));
		lblCadastrodeVeiculos.setBounds(301, -6, 248, 49);
		CadastrodeVeiculos.getContentPane().add(lblCadastrodeVeiculos);

		JLabel lblMarca = new JLabel("Marca");
		lblMarca.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblMarca.setForeground(new Color(255, 255, 255));
		lblMarca.setBackground(new Color(255, 255, 255));
		lblMarca.setBounds(217, 52, 46, 15);
		CadastrodeVeiculos.getContentPane().add(lblMarca);

		JLabel lblQuilometragem = new JLabel("Quilometragem");
		lblQuilometragem.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblQuilometragem.setForeground(new Color(255, 255, 255));
		lblQuilometragem.setBounds(333, 52, 103, 14);
		CadastrodeVeiculos.getContentPane().add(lblQuilometragem);

		JLabel lblRanavam = new JLabel("Código Ranavam");
		lblRanavam.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblRanavam.setForeground(new Color(255, 255, 255));
		lblRanavam.setBounds(503, 52, 118, 14);
		CadastrodeVeiculos.getContentPane().add(lblRanavam);

		JLabel lblNewLabel_1 = new JLabel("Ano de Fabricação");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblNewLabel_1.setBounds(333, 111, 128, 14);
		CadastrodeVeiculos.getContentPane().add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Chassi");
		lblNewLabel_2.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setBounds(503, 111, 46, 14);
		CadastrodeVeiculos.getContentPane().add(lblNewLabel_2);

		JLabel lblCor = new JLabel("Cor");
		lblCor.setForeground(new Color(255, 255, 255));
		lblCor.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblCor.setBounds(217, 111, 46, 14);
		CadastrodeVeiculos.getContentPane().add(lblCor);

		JLabel lblCidade = new JLabel("Cidade");
		lblCidade.setForeground(new Color(255, 255, 255));
		lblCidade.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblCidade.setBounds(330, 164, 46, 14);
		CadastrodeVeiculos.getContentPane().add(lblCidade);

		JLabel lblModelo = new JLabel("Modelo");
		lblModelo.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblModelo.setForeground(new Color(255, 255, 255));
		lblModelo.setBounds(220, 164, 83, 14);
		CadastrodeVeiculos.getContentPane().add(lblModelo);

		JLabel lblPlaca = new JLabel("Placa");
		lblPlaca.setForeground(new Color(255, 255, 255));
		lblPlaca.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblPlaca.setBounds(330, 224, 46, 14);
		CadastrodeVeiculos.getContentPane().add(lblPlaca);

		JLabel lblUF = new JLabel("UF");
		lblUF.setForeground(new Color(255, 255, 255));
		lblUF.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblUF.setBounds(568, 162, 18, 18);
		CadastrodeVeiculos.getContentPane().add(lblUF);

		JLabel lblCombustivel = new JLabel("Combustivel");
		lblCombustivel.setForeground(new Color(255, 255, 255));
		lblCombustivel.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblCombustivel.setBounds(217, 224, 83, 14);
		CadastrodeVeiculos.getContentPane().add(lblCombustivel);

		JLabel lblPreco = new JLabel("Preço");
		lblPreco.setForeground(new Color(255, 255, 255));
		lblPreco.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblPreco.setBounds(217, 285, 46, 14);
		CadastrodeVeiculos.getContentPane().add(lblPreco);

		textMarca = new JTextField();
		textMarca.setBounds(217, 77, 86, 20);
		CadastrodeVeiculos.getContentPane().add(textMarca);
		textMarca.setColumns(10);

		textQuilometragem = new JTextField();
		textQuilometragem.setColumns(10);
		textQuilometragem.setBounds(331, 77, 130, 20);
		CadastrodeVeiculos.getContentPane().add(textQuilometragem);

		textCodigo = new JTextField();
		textCodigo.setColumns(10);
		textCodigo.setBounds(503, 77, 118, 20);
		CadastrodeVeiculos.getContentPane().add(textCodigo);

		textCor = new JTextField();
		textCor.setColumns(10);
		textCor.setBounds(217, 136, 86, 20);
		CadastrodeVeiculos.getContentPane().add(textCor);

		textModelo = new JTextField();
		textModelo.setColumns(10);
		textModelo.setBounds(217, 189, 86, 20);
		CadastrodeVeiculos.getContentPane().add(textModelo);

		textCombustivel = new JTextField();
		textCombustivel.setColumns(10);
		textCombustivel.setBounds(217, 249, 86, 20);
		CadastrodeVeiculos.getContentPane().add(textCombustivel);

		textAnodeFabricação = new JTextField();
		textAnodeFabricação.setColumns(10);
		textAnodeFabricação.setBounds(329, 136, 132, 20);
		CadastrodeVeiculos.getContentPane().add(textAnodeFabricação);

		textCidade = new JTextField();
		textCidade.setColumns(10);
		textCidade.setBounds(329, 189, 132, 20);
		CadastrodeVeiculos.getContentPane().add(textCidade);

		textPreco = new JTextField();
		textPreco.setColumns(10);
		textPreco.setBounds(217, 305, 132, 20);
		CadastrodeVeiculos.getContentPane().add(textPreco);

		textPlaca = new JTextField();
		textPlaca.setColumns(10);
		textPlaca.setBounds(327, 249, 67, 20);
		CadastrodeVeiculos.getContentPane().add(textPlaca);

		textUF = new JTextField();
		textUF.setColumns(10);
		textUF.setBounds(569, 189, 49, 20);
		CadastrodeVeiculos.getContentPane().add(textUF);

		textChassi = new JTextField();
		textChassi.setColumns(10);
		textChassi.setBounds(503, 136, 118, 20);
		CadastrodeVeiculos.getContentPane().add(textChassi);
		
		// Botão "Lançar no Sistema"
		JButton btnLancaSistema = new JButton("Lançar no Sistema");

		btnLancaSistema.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		            String marca = textMarca.getText();
		            String cidade = textCidade.getText();
		            String chassi = textChassi.getText();
		            String cor = textCor.getText();
		            String modelo = textModelo.getText();
		            String placa = (String) textPlaca.getText();
		            String combustivel = textCombustivel.getText();
		            String uf = textUF.getText();
		            
		            long codigo = Long.parseLong(textCodigo.getText());
		            int ano_fabricacao = Integer.parseInt(textAnodeFabricação.getText());
		            int quilometragem = Integer.parseInt(textQuilometragem.getText());
		            double preco = Double.parseDouble(textPreco.getText());

		            if (bd.CadastrarVeiculo(marca, ano_fabricacao, codigo,quilometragem, cidade, chassi, cor, preco, modelo, placa, combustivel, uf)) {
		                JOptionPane.showMessageDialog(null, "Cadastro efetuado com sucesso!", "Cadastro de Veículos", JOptionPane.INFORMATION_MESSAGE);
		            } else {
		                JOptionPane.showMessageDialog(null, "Erro no cadastro!", "Cadastro de Veículos", JOptionPane.ERROR_MESSAGE);
		            }

 
		    }
		});

		btnLancaSistema.setForeground(new Color(47, 47, 255));
		btnLancaSistema.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		btnLancaSistema.setBounds(486, 244, 160, 27);
		CadastrodeVeiculos.getContentPane().add(btnLancaSistema);


		// Botão "Cancelar Cadastro"
		JButton btnCancelarCadastro = new JButton("Cancelar Cadastro");

		btnCancelarCadastro.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		       
		    }
		});

		btnCancelarCadastro.setForeground(new Color(255, 0, 0));
		btnCancelarCadastro.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		btnCancelarCadastro.setBounds(486, 280, 160, 27);
		CadastrodeVeiculos.getContentPane().add(btnCancelarCadastro);
		JLabel lblLogo = new JLabel("Logo");
		lblLogo.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblLogo.setForeground(new Color(255, 255, 255));
		lblLogo.setBounds(730, 250, 46, 14);
		CadastrodeVeiculos.getContentPane().add(lblLogo);

		


		// botão cadastro de veiculo
		JLabel lblNewLabel_5 = new JLabel("Cadastrar novo veículo");
		lblNewLabel_5.setForeground(new Color(255, 255, 255));
		lblNewLabel_5.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
		lblNewLabel_5.setBounds(43, 96, 148, 14);
		CadastrodeVeiculos.getContentPane().add(lblNewLabel_5);

		// Ver Lista de veiculos
		JLabel lblVer_Lista_de_veiculos = new JLabel("Ver Lista de veiculos");
		lblVer_Lista_de_veiculos.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent e) {
				ListaVeiculoSpeed Ls = new ListaVeiculoSpeed(); 
				Ls.ListaVeiculoSpeed.setVisible(true);
				CadastrodeVeiculos.setVisible(false);
			}
		});
		lblVer_Lista_de_veiculos.setForeground(Color.WHITE);
		lblVer_Lista_de_veiculos.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
		lblVer_Lista_de_veiculos.setBounds(43, 156, 123, 31);
		CadastrodeVeiculos.getContentPane().add(lblVer_Lista_de_veiculos);

		// Comunicar Venda
		JLabel lblComunicar_Venda = new JLabel("Comunicar Venda");
		lblComunicar_Venda.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				VendaVeiculoSpeed vs = new VendaVeiculoSpeed(); 
				vs.VendaVeiculoSpeed.setVisible(true);
				CadastrodeVeiculos.setVisible(false); 			}
		});
		lblComunicar_Venda.setForeground(Color.WHITE);
		lblComunicar_Venda.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
		lblComunicar_Venda.setBounds(43, 214, 148, 34);
		CadastrodeVeiculos.getContentPane().add(lblComunicar_Venda);

		// Editar veiculos
		JLabel lblEditar_Veiculos = new JLabel("Editar Veículos");
		lblEditar_Veiculos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				EditarVeiculos Ev = new EditarVeiculos();
				CadastrodeVeiculos.setVisible(false); 
			}
		});
		lblEditar_Veiculos.setForeground(Color.WHITE);
		lblEditar_Veiculos.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
		lblEditar_Veiculos.setBounds(43, 277, 148, 48);
		CadastrodeVeiculos.getContentPane().add(lblEditar_Veiculos);



        // speed_up
		JLabel lblNewLabel = new JLabel("Speed-Up");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("Segoe UI Black", Font.BOLD, 19));
		lblNewLabel.setBounds(52, -12, 96, 62);
		CadastrodeVeiculos.getContentPane().add(lblNewLabel);
		
		JLabel lblimgfundo = new JLabel("");
		ImageIcon imgfundo = new ImageIcon(getClass().getResource("/img/fundoPadrão_685x369.jpeg"));
		Image origim = imgfundo.getImage();
		Image editar = origim.getScaledInstance(703, 403, Image.SCALE_SMOOTH);
		ImageIcon imgFinal = new ImageIcon(editar);
		lblimgfundo.setIcon(imgFinal);
		lblimgfundo.setBounds(0, 0, 703, 403);
		CadastrodeVeiculos.getContentPane().add(lblimgfundo);
		

		
		
	}
}
