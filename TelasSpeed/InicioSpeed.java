package TelasSpeed;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Toolkit;

public class InicioSpeed {

	JFrame InicioSpeed;

	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the application.
	 */
	public InicioSpeed() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		InicioSpeed = new JFrame();
		InicioSpeed.setIconImage(Toolkit.getDefaultToolkit().getImage((getClass().getResource("/img/LOGO.png"))));
		InicioSpeed.setBounds(100, 100, 707, 409);
		InicioSpeed.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		InicioSpeed.getContentPane().setLayout(null);
		ImageIcon img_fundo3 =new ImageIcon("C:\\Users\\SENAI - REDE\\eclipse-workspace\\TesteSpeed_up\\bin\\img_fundo3\\a3554c7d-bda8-4c9d-8ba8-f6563529b150.jpg");
		Image origim = img_fundo3.getImage();
		Image editar = origim.getScaledInstance(670,339, Image.SCALE_SMOOTH);
		ImageIcon imgFinal = new ImageIcon(editar);
	
		
		JLabel lblDeslogarSair = new JLabel("Deslogar/ Sair");
		lblDeslogarSair.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				InicioSpeed Is = new InicioSpeed();
				InicioSpeed.setVisible(false);

			}
		});
		
		JLabel lblimg_config = new JLabel("");
		lblimg_config.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				ListadeColaborador Lc = new ListadeColaborador();
				Lc.ListadeColaborador.setVisible(true);
				InicioSpeed.setVisible(false);

			}
		});
		ImageIcon img_config = new ImageIcon(getClass().getResource("/img/settings.png"));
		Image ori = img_config.getImage();
		Image edit = ori.getScaledInstance(25, 25, Image.SCALE_SMOOTH);
		ImageIcon imgFinal3 = new ImageIcon(edit);
		lblimg_config.setIcon(imgFinal3);  
		lblimg_config.setBounds(135, 330, 37, 29);
		InicioSpeed.getContentPane().add(lblimg_config);
		
		JLabel lblmig_voltar = new JLabel("");
		lblmig_voltar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				LoginSpeed ls = new LoginSpeed();
                InicioSpeed.setVisible(false);
			}
		});
		
		ImageIcon mig_voltar = new ImageIcon(getClass().getResource("/img/back (1) (1).png"));
		Image origim1 = mig_voltar.getImage();
		Image editar1 = origim1.getScaledInstance(15, 15, Image.SCALE_SMOOTH);
		ImageIcon imgFinal1 = new ImageIcon(editar1);
		lblmig_voltar.setIcon(imgFinal1);
		lblmig_voltar.setBounds(21, 11, 27, 19);
		InicioSpeed.getContentPane().add(lblmig_voltar);

		lblDeslogarSair.setForeground(new Color(255, 255, 255));
		lblDeslogarSair.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
		lblDeslogarSair.setBounds(33, 335, 95, 24);
		InicioSpeed.getContentPane().add(lblDeslogarSair);
		
		

		
		JLabel lblComunicarVenda = new JLabel("Comunicar venda\r\n");
		lblComunicarVenda.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				VendaVeiculoSpeed vs = new VendaVeiculoSpeed(); 
				vs.VendaVeiculoSpeed.setVisible(true);
				InicioSpeed.setVisible(false); 
			}
		});
		lblComunicarVenda.setForeground(Color.WHITE);
		lblComunicarVenda.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
		lblComunicarVenda.setBounds(33, 209, 158, 14);
		InicioSpeed.getContentPane().add(lblComunicarVenda);
		
		JLabel lblEditarVeiculos = new JLabel("Editar veículos");
		lblEditarVeiculos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				EditarVeiculos Ev = new EditarVeiculos();
				InicioSpeed.setVisible(false); 

			}
		});
		lblEditarVeiculos.setForeground(Color.WHITE);
		lblEditarVeiculos.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
		lblEditarVeiculos.setBounds(33, 268, 158, 14);
		InicioSpeed.getContentPane().add(lblEditarVeiculos);
		
		JLabel lblListaVeiculos = new JLabel(" Ver lista de veículos");
		lblListaVeiculos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				ListaVeiculoSpeed Ls = new ListaVeiculoSpeed(); 
				Ls.ListaVeiculoSpeed.setVisible(true);
				InicioSpeed.setVisible(false); 
				
			}
		});
		lblListaVeiculos.setForeground(Color.WHITE);
		lblListaVeiculos.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
		lblListaVeiculos.setBounds(33, 149, 158, 14);
		InicioSpeed.getContentPane().add(lblListaVeiculos);
		
		JLabel lblCadastrarNovoVeiculo = new JLabel("Cadastrar novo veículo");
		lblCadastrarNovoVeiculo.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				CadastrodeVeiculos Cv = new CadastrodeVeiculos();
				Cv.CadastrodeVeiculos.setVisible(true);
				InicioSpeed.setVisible(false); 

			}
		});
		lblCadastrarNovoVeiculo.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
		lblCadastrarNovoVeiculo.setForeground(new Color(255, 255, 255));
		lblCadastrarNovoVeiculo.setBounds(33, 90, 158, 14);
		
		InicioSpeed.getContentPane().add(lblCadastrarNovoVeiculo);
		
		JLabel lblGerenciador = new JLabel("Speed-Up\r\n\r\n");
		lblGerenciador.setForeground(new Color(255, 255, 255));
		lblGerenciador.setFont(new Font("Segoe UI Black", Font.BOLD, 19));
		lblGerenciador.setBounds(41, 2, 115, 33);
		InicioSpeed.getContentPane().add(lblGerenciador);
		

		
		JLabel lblTelaInicial = new JLabel("Tela Inicial");
		lblTelaInicial.setForeground(new Color(0, 74, 173));
		lblTelaInicial.setFont(new Font("Segoe UI Black", Font.BOLD, 23));
		lblTelaInicial.setBounds(357, 2, 144, 35);
		InicioSpeed.getContentPane().add(lblTelaInicial);
		
		JLabel lblimg_fundo = new JLabel("");
		ImageIcon img_fundo = new ImageIcon(getClass().getResource("/img/fundoPadrão_685x369.jpeg"));
		Image origi = img_fundo.getImage();
		Image edita = origi.getScaledInstance(685, 369, Image.SCALE_SMOOTH);
		ImageIcon imgFinal2 = new ImageIcon(edita);
		lblimg_fundo.setIcon(imgFinal2);
		lblimg_fundo.setBounds(0, 1, 685, 369);
		InicioSpeed.getContentPane().add(lblimg_fundo);
		
		

	}
}
