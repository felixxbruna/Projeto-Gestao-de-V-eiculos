package TelasSpeed;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.BorderLayout;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;

import controlleSpeed.FuncaoSpeed;
import modell.BancodeDados1;

import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Toolkit;

public class VendaVeiculoSpeed {

	JFrame VendaVeiculoSpeed;
	private JTextField textveiculovendido;
	private JTextField textComprador;
	private JTextField textvendedor;
	private JTextField textvalor;
	private JTextField textEntrada;
	private JTextField textvalorParcela;
	private JTextField textcpf;

	BancodeDados1 bd = new BancodeDados1();
	FuncaoSpeed fc = new FuncaoSpeed();
	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the application.
	 */
	public VendaVeiculoSpeed() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		VendaVeiculoSpeed = new JFrame();
		VendaVeiculoSpeed.setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/LOGO.png")));
		VendaVeiculoSpeed.setBounds(100, 100, 715, 435);
		VendaVeiculoSpeed.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		VendaVeiculoSpeed.getContentPane().setLayout(null);
		
		ImageIcon img_fundo4 = new ImageIcon("C:\\Users\\SENAI - REDE\\eclipse-workspace\\TesteSpeed_up\\bin\\img_fundo4\\fundoPadrão_670x390.jpeg");
		Image origim = img_fundo4.getImage();
		Image editar = origim.getScaledInstance(670, 339, Image.SCALE_SMOOTH);
		ImageIcon imgFinal = new ImageIcon(editar);
		
		JLabel lblmig_voltar = new JLabel("");
		lblmig_voltar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				InicioSpeed Is = new InicioSpeed();
                Is.InicioSpeed.setVisible(true);
                VendaVeiculoSpeed.setVisible(false);
			}
		});
		
		ImageIcon mig_voltar = new ImageIcon(getClass().getResource("/img/back (1) (1).png"));
		Image origim1 = mig_voltar.getImage();
		Image editar1 = origim1.getScaledInstance(15, 15, Image.SCALE_SMOOTH);
		ImageIcon imgFinal1 = new ImageIcon(editar1);
		lblmig_voltar.setIcon(imgFinal1);
		lblmig_voltar.setBounds(29, 11, 27, 19);
		VendaVeiculoSpeed.getContentPane().add(lblmig_voltar);
		
		JLabel lblVendedor_1_1 = new JLabel("Forma de pagamento");
		lblVendedor_1_1.setForeground(Color.WHITE);
		lblVendedor_1_1.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblVendedor_1_1.setBounds(221, 217, 140, 18);
		VendaVeiculoSpeed.getContentPane().add(lblVendedor_1_1);
		
	
		
		JButton btnCancelarVenda = new JButton("Cancelar Venda");
		btnCancelarVenda.setForeground(new Color(0, 74, 173));
		btnCancelarVenda.setFont(new Font("Segoe UI Black", Font.BOLD, 11));
		btnCancelarVenda.setBounds(523, 304, 125, 28);
		VendaVeiculoSpeed.getContentPane().add(btnCancelarVenda);
		
		JLabel lblcpf = new JLabel("Cpf do comprador\r\n");
		lblcpf.setForeground(Color.WHITE);
		lblcpf.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblcpf.setBounds(491, 163, 125, 23);
		VendaVeiculoSpeed.getContentPane().add(lblcpf);
		
		textcpf = new JTextField();
		textcpf.setColumns(10);
		textcpf.setBounds(497, 197, 151, 20);
		VendaVeiculoSpeed.getContentPane().add(textcpf);
		
		textvalorParcela = new JTextField();
		textvalorParcela.setColumns(10);
		textvalorParcela.setBounds(497, 132, 151, 20);
		VendaVeiculoSpeed.getContentPane().add(textvalorParcela);
		
		JLabel lblValorPorParcela = new JLabel("Valor por Parcela");
		lblValorPorParcela.setForeground(Color.WHITE);
		lblValorPorParcela.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblValorPorParcela.setBounds(491, 107, 125, 20);
		VendaVeiculoSpeed.getContentPane().add(lblValorPorParcela);
		
		textEntrada = new JTextField();
		textEntrada.setColumns(10);
		textEntrada.setBounds(491, 76, 157, 20);
		VendaVeiculoSpeed.getContentPane().add(textEntrada);
		
		JLabel lblEntrada = new JLabel("Entrada");
		lblEntrada.setForeground(Color.WHITE);
		lblEntrada.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblEntrada.setBounds(497, 51, 66, 14);
		VendaVeiculoSpeed.getContentPane().add(lblEntrada);
		
		JComboBox comboBoxpagamento = new JComboBox();
		comboBoxpagamento.setModel(new DefaultComboBoxModel(new String[] {"Debito", "Boleto", "Credito 1x", "Credito 2x", "Credito 3x", "Credito 4x", "Credito 5x", "Credito 6x", "Credito 7x", "Credito 8x", "Credito 9x", "Credito 10x", "Credito 11x", "Credito 12x", "Credito 13x", "Credito 14x", "Credito 15x", "Credito 16x", "Credito 17x", "Credito 18x", "Credito 19x", "Credito 20x", "Credito 21x", "Credito 22x", "Credito 23x", "Credito 24x", "Credito 25x"}));
		comboBoxpagamento.setBounds(221, 246, 171, 22);
		VendaVeiculoSpeed.getContentPane().add(comboBoxpagamento);
		
		textvalor = new JTextField();
		textvalor.setColumns(10);
		textvalor.setBounds(225, 305, 167, 20);
		VendaVeiculoSpeed.getContentPane().add(textvalor);
		
		JLabel lblValor = new JLabel("Valor");
		lblValor.setForeground(Color.WHITE);
		lblValor.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblValor.setBounds(221, 289, 51, 14);
		VendaVeiculoSpeed.getContentPane().add(lblValor);
		
		textvendedor = new JTextField();
		textvendedor.setColumns(10);
		textvendedor.setBounds(221, 182, 171, 20);
		VendaVeiculoSpeed.getContentPane().add(textvendedor);
		
		JLabel lblVendedor = new JLabel("Vendedor\r\n");
		lblVendedor.setForeground(Color.WHITE);
		lblVendedor.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblVendedor.setBounds(221, 162, 140, 14);
		VendaVeiculoSpeed.getContentPane().add(lblVendedor);
		
		textComprador = new JTextField();
		textComprador.setColumns(10);
		textComprador.setBounds(221, 132, 171, 20);
		VendaVeiculoSpeed.getContentPane().add(textComprador);
		
		JLabel lblComprador = new JLabel("Comprador");
		lblComprador.setForeground(Color.WHITE);
		lblComprador.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblComprador.setBounds(221, 111, 140, 14);
		VendaVeiculoSpeed.getContentPane().add(lblComprador);
		
		JLabel lblNewLabel = new JLabel("Veículo a ser vendido");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblNewLabel.setBounds(214, 51, 147, 14);
		VendaVeiculoSpeed.getContentPane().add(lblNewLabel);
		
		textveiculovendido = new JTextField();
		textveiculovendido.setBounds(221, 76, 171, 20);
		VendaVeiculoSpeed.getContentPane().add(textveiculovendido);
		textveiculovendido.setColumns(10);
		

		
		JLabel lblVendaVeiculos = new JLabel("Venda de Veículos");
		lblVendaVeiculos.setForeground(new Color(0, 74, 173));
		lblVendaVeiculos.setFont(new Font("Segoe UI Black", Font.BOLD, 23));
		lblVendaVeiculos.setBounds(317, 0, 229, 29);
		VendaVeiculoSpeed.getContentPane().add(lblVendaVeiculos);
		
		JLabel lblGerenciador = new JLabel("Speed-Up\r\n\r\n");
		lblGerenciador.setForeground(Color.WHITE);
		lblGerenciador.setFont(new Font("Segoe UI Black", Font.BOLD, 19));
		lblGerenciador.setBounds(48, 0, 125, 29);
		VendaVeiculoSpeed.getContentPane().add(lblGerenciador);
		
		JLabel lblComunicarVenda = new JLabel("Comunicar venda\r\n");
		lblComunicarVenda.setForeground(Color.WHITE);
		lblComunicarVenda.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
		lblComunicarVenda.setBounds(43, 217, 158, 28);
		VendaVeiculoSpeed.getContentPane().add(lblComunicarVenda);
		
		JLabel lblListaVeiculos = new JLabel(" Ver lista de veículos");
		lblListaVeiculos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				ListaVeiculoSpeed Ls = new ListaVeiculoSpeed(); 
				Ls.ListaVeiculoSpeed.setVisible(true);
				VendaVeiculoSpeed.setVisible(false);
			}
		});
		lblListaVeiculos.setForeground(Color.WHITE);
		lblListaVeiculos.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
		lblListaVeiculos.setBounds(41, 164, 147, 17);
		VendaVeiculoSpeed.getContentPane().add(lblListaVeiculos);
		
		JLabel lblCadastrarNovoVeiculo = new JLabel("Cadastrar novo veículo");
		lblCadastrarNovoVeiculo.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				CadastrodeVeiculos Cv = new CadastrodeVeiculos();
				Cv.CadastrodeVeiculos.setVisible(true);
				VendaVeiculoSpeed.setVisible(false); 
			}
		});
		lblCadastrarNovoVeiculo.setForeground(Color.WHITE);
		lblCadastrarNovoVeiculo.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
		lblCadastrarNovoVeiculo.setBounds(41, 92, 147, 28);
		VendaVeiculoSpeed.getContentPane().add(lblCadastrarNovoVeiculo);
		
		JLabel lblComunicarVenda_1 = new JLabel("Editar veículo");
		lblComunicarVenda_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				EditarVeiculos Ev = new EditarVeiculos();
				VendaVeiculoSpeed.setVisible(false);
			}
		});
		lblComunicarVenda_1.setForeground(Color.WHITE);
		lblComunicarVenda_1.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
		lblComunicarVenda_1.setBounds(48, 288, 158, 17);
		VendaVeiculoSpeed.getContentPane().add(lblComunicarVenda_1);
		

		JButton btnFinalizarVenda = new JButton("Finalizar Venda");
		btnFinalizarVenda.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

	            String veiculo_vendido = textveiculovendido.getText();
	            String nome_comprador = textComprador.getText();
	            String nome_vendedor = textvendedor.getText();
	            String forma_pagamento = comboBoxpagamento.getSelectedItem().toString();
	           
	           
	            long cpf_comprador = Long.parseLong(textcpf.getText());
	            double valor_total = Integer.parseInt(textvalor.getText());
	            double valor_parcela = Integer.parseInt(textvalorParcela.getText());
	            double entrada = Double.parseDouble(textEntrada.getText());

	           
	            if (bd.CadastrarVenda( veiculo_vendido, valor_total,  nome_comprador, cpf_comprador , nome_vendedor,  forma_pagamento, entrada, valor_parcela)) {
	                JOptionPane.showMessageDialog(null, "Cadastro efetuado com sucesso!", "Cadastro de Veículos", JOptionPane.INFORMATION_MESSAGE);
	            } else {
	                JOptionPane.showMessageDialog(null, "Erro no cadastro!", "Cadastro de Veículos", JOptionPane.ERROR_MESSAGE);
	            }


			}
		});
		btnFinalizarVenda.setForeground(new Color(0, 74, 173));
		btnFinalizarVenda.setFont(new Font("Segoe UI Black", Font.BOLD, 11));
		btnFinalizarVenda.setBounds(523, 260, 125, 28);
		VendaVeiculoSpeed.getContentPane().add(btnFinalizarVenda);
		
		JLabel lblimgfundo = new JLabel("");
		ImageIcon imgfundo = new ImageIcon(getClass().getResource("/img/fundoPadrão_685x369.jpeg"));
		Image origi = imgfundo.getImage();
		Image edita = origi.getScaledInstance(703, 403, Image.SCALE_SMOOTH);
		ImageIcon imgFinal11 = new ImageIcon(edita);
		lblimgfundo.setIcon(imgFinal11);
		lblimgfundo.setBounds(0, 0, 703, 403);
		VendaVeiculoSpeed.getContentPane().add(lblimgfundo);
	}
}
