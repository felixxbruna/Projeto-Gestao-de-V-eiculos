package TelasSpeed;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

import modell.BancodeDados1;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Window;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import java.awt.Toolkit;
import javax.swing.JTable;

public class ListadeColaborador {

	JFrame ListadeColaborador;
	    private DefaultTableModel modelo;
	    private JTable tabela;

	    public ListadeColaborador() {
	        initialize();
	    }

	    private void initialize() {
	        ListadeColaborador = new JFrame();
	        ListadeColaborador.setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/LOGO.png")));
	        ListadeColaborador.setBounds(100, 100, 670, 394);
	        ListadeColaborador.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        ListadeColaborador.getContentPane().setLayout(null);

	     	JLabel lblmig_voltar = new JLabel("");
			lblmig_voltar.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					InicioSpeed Is = new InicioSpeed();
	                Is.InicioSpeed.setVisible(true);
	                ListadeColaborador.setVisible(false);
				}
			});
			
			ImageIcon mig_voltar = new ImageIcon(getClass().getResource("/img/back (1) (1).png"));
			Image origim1 = mig_voltar.getImage();
			Image editar1 = origim1.getScaledInstance(15, 15, Image.SCALE_SMOOTH);
			ImageIcon imgFinal1 = new ImageIcon(editar1);
			lblmig_voltar.setIcon(imgFinal1);
			lblmig_voltar.setBounds(20, 11, 36, 19);
			ListadeColaborador.getContentPane().add(lblmig_voltar);
			
	        JLabel lblListadeColaborador = new JLabel("Lista de Colaborador");
	        lblListadeColaborador.setForeground(new Color(0, 79, 173));
	        lblListadeColaborador.setFont(new Font("Segoe UI Black", Font.BOLD, 23));
	        lblListadeColaborador.setBounds(303, 0, 248, 37);
	        ListadeColaborador.getContentPane().add(lblListadeColaborador);

	        JLabel lblNewLabel_5 = new JLabel("Cadastrar  Colaborador");
	        lblNewLabel_5.addMouseListener(new MouseAdapter() {
	            @Override
	            public void mouseClicked(MouseEvent e) {
	                CadastroColaboradorSpeed Cs = new CadastroColaboradorSpeed();
	                Cs.CadastroColaboradorSpeed.setVisible(true);
	                ListadeColaborador.setVisible(false);
	            }
	        });
	        lblNewLabel_5.setForeground(new Color(255, 255, 255));
	        lblNewLabel_5.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
	        lblNewLabel_5.setBounds(32, 94, 148, 23);
	        ListadeColaborador.getContentPane().add(lblNewLabel_5);

	        JLabel lblVer_Lista_de_veiculos = new JLabel("Lista de Colaboradores");
	        lblVer_Lista_de_veiculos.addMouseListener(new MouseAdapter() {
	            @Override
	            public void mouseClicked(MouseEvent e) {
	                // adicionar o código se quiser
	            }
	        });
	        lblVer_Lista_de_veiculos.setForeground(Color.WHITE);
	        lblVer_Lista_de_veiculos.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
	        lblVer_Lista_de_veiculos.setBounds(32, 149, 148, 17);
	        ListadeColaborador.getContentPane().add(lblVer_Lista_de_veiculos);

	        JLabel lblHistoricode_Venda = new JLabel("Historico de Vendas");
	        lblHistoricode_Venda.addMouseListener(new MouseAdapter() {
	            @Override
	            public void mouseClicked(MouseEvent e) {
	                TelaHistoricoVendas Hv = new TelaHistoricoVendas();
	                ListadeColaborador.setVisible(false);
	            }
	        });
	        lblHistoricode_Venda.setForeground(Color.WHITE);
	        lblHistoricode_Venda.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
	        lblHistoricode_Venda.setBounds(32, 197, 148, 14);
	        ListadeColaborador.getContentPane().add(lblHistoricode_Venda);

	        JLabel lblNewLabel_1 = new JLabel("Speed-Up");
	        lblNewLabel_1.setForeground(Color.WHITE);
	        lblNewLabel_1.setFont(new Font("Segoe UI Black", Font.BOLD, 19));
	        lblNewLabel_1.setBounds(45, 3, 96, 27);
	        ListadeColaborador.getContentPane().add(lblNewLabel_1);

	        // === Aqui começa o painel e a tabela ===
	        JPanel painelTabela = new JPanel();
	        painelTabela.setBounds(205, 80, 460, 250);
	        painelTabela.setBackground(new Color(0, 79, 173));
	        painelTabela.setLayout(null);
	        ListadeColaborador.getContentPane().add(painelTabela);

	        modelo = new DefaultTableModel(
	            new Object[] {"Nome Completo", "CPF", "Endereço", "Bairro", "CEP"}, 0);
	         BancodeDados1.carregarColaborador(modelo);

	        tabela = new JTable(modelo);
	        tabela.setBackground(Color.WHITE);
	        tabela.setForeground(new Color(0, 79, 173));
	        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 14));
	        tabela.getTableHeader().setBackground(new Color(0, 78, 173));
	        tabela.getTableHeader().setForeground(Color.WHITE);

	        JScrollPane scroll = new JScrollPane(tabela);
	        scroll.setBounds(0, 0, 460, 250);
	        painelTabela.add(scroll);

	    

	        JLabel lblimg_historico = new JLabel("");
	        ImageIcon img_historico = new ImageIcon("C:\\Users\\SENAI - REDE\\eclipse-workspace\\TesteSpeed_up\\bin\\img\\historico_700x365.png");
	        Image origim = img_historico.getImage();
	        Image editar = origim.getScaledInstance(685, 369, Image.SCALE_SMOOTH);
	        lblimg_historico.setBounds(0, 0, 685, 369);
	        ImageIcon imgFinal = new ImageIcon(editar);
	        lblimg_historico.setIcon(imgFinal);
	        ListadeColaborador.getContentPane().add(lblimg_historico);
	    }
	}