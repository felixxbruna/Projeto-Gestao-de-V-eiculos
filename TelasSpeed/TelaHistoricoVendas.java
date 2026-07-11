package TelasSpeed;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import modell.BancodeDados1;

public class TelaHistoricoVendas {

    private JFrame HistoricoVendas;
    private JTable tabelaVendas;
    private DefaultTableModel modelo;
    
    

    public TelaHistoricoVendas() {
        initialize(); // Monta a interface
    }

    private void initialize() {
        HistoricoVendas = new JFrame();
        HistoricoVendas.setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\SENAI - REDE\\eclipse-workspace\\TesteSpeed_up\\src\\img\\LOGO.png"));
        HistoricoVendas.setBounds(100, 100, 704, 384);
        HistoricoVendas.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        HistoricoVendas.getContentPane().setLayout(null);
        BancodeDados1 bd = new BancodeDados1();

    	JLabel lblmig_voltar = new JLabel("");
		lblmig_voltar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				InicioSpeed Is = new InicioSpeed();
                Is.InicioSpeed.setVisible(true);
                HistoricoVendas.setVisible(false);
			}
		});
		
		ImageIcon mig_voltar = new ImageIcon(getClass().getResource("/img/back (1) (1).png"));
		Image origim1 = mig_voltar.getImage();
		Image editar1 = origim1.getScaledInstance(15, 15, Image.SCALE_SMOOTH);
		ImageIcon imgFinal1 = new ImageIcon(editar1);
		lblmig_voltar.setIcon(imgFinal1);
		lblmig_voltar.setBounds(29, 11, 27, 19);
		HistoricoVendas.getContentPane().add(lblmig_voltar);
		
        JLabel lblHistorico = new JLabel("Histórico de Vendas");
        lblHistorico.setForeground(new Color(0, 79, 173));
        lblHistorico.setFont(new Font("Segoe UI Black", Font.BOLD, 23));
        lblHistorico.setBounds(309, 0, 249, 32);
        HistoricoVendas.getContentPane().add(lblHistorico);

        JPanel panel = new JPanel();
        panel.setBounds(205, 43, 469, 287);
        panel.setBackground(new Color(0, 79, 173));
        HistoricoVendas.getContentPane().add(panel);
        
        
        modelo = new DefaultTableModel(
            new Object[]{"Veículo", "Comprador", "Vendedor", "Forma de Pagamento", "Valor Líquido"}, 0);
         BancodeDados1.carregarHistorico(modelo);

        HistoricoVendas.setVisible(true); // Exibe a janela
      

        
        tabelaVendas = new JTable(modelo);
        tabelaVendas.setBackground(new Color(255, 255, 255));
        tabelaVendas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabelaVendas.setForeground(new Color(0, 79, 173));
        tabelaVendas.getTableHeader().setBackground(new Color(0, 78, 173));
        tabelaVendas.getTableHeader().setForeground(Color.WHITE);

        panel.setLayout(null);
        JScrollPane scroll = new JScrollPane(tabelaVendas);
        scroll.setBounds(0, 0, 469, 287);
        panel.add(scroll);

        JLabel lblNewLabel_5 = new JLabel("Cadastrar Colaborador");
        lblNewLabel_5.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                CadastroColaboradorSpeed Cs = new CadastroColaboradorSpeed();
                Cs.CadastroColaboradorSpeed.setVisible(true);
                HistoricoVendas.setVisible(false);
            }
        });
        lblNewLabel_5.setForeground(new Color(255, 255, 255));
        lblNewLabel_5.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblNewLabel_5.setBounds(32, 100, 148, 17);
        HistoricoVendas.getContentPane().add(lblNewLabel_5);

        JLabel lblVer_Lista_de_veiculos = new JLabel(" Lista de Colaborador");
        lblVer_Lista_de_veiculos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                ListadeColaborador Lc = new ListadeColaborador();
                Lc.ListadeColaborador.setVisible(true);
                HistoricoVendas.setVisible(false);
            }
        });
        lblVer_Lista_de_veiculos.setForeground(Color.WHITE);
        lblVer_Lista_de_veiculos.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblVer_Lista_de_veiculos.setBounds(32, 149, 148, 17);
        HistoricoVendas.getContentPane().add(lblVer_Lista_de_veiculos);

        JLabel lblHistoricode_Venda = new JLabel("Historico de Vendas");
        lblHistoricode_Venda.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Nada aqui no momento
            }
        });
        lblHistoricode_Venda.setForeground(Color.WHITE);
        lblHistoricode_Venda.setFont(new Font("Segoe UI Black", Font.PLAIN, 12));
        lblHistoricode_Venda.setBounds(32, 195, 148, 14);
        HistoricoVendas.getContentPane().add(lblHistoricode_Venda);

        JLabel lblNewLabel_1 = new JLabel("Speed-Up");
        lblNewLabel_1.setForeground(Color.WHITE);
        lblNewLabel_1.setFont(new Font("Segoe UI Black", Font.BOLD, 19));
        lblNewLabel_1.setBounds(54, 0, 96, 32);
        HistoricoVendas.getContentPane().add(lblNewLabel_1);

        JLabel lblhistorico = new JLabel("");
        ImageIcon historico = new ImageIcon("C:\\Users\\SENAI - REDE\\eclipse-workspace\\TesteSpeed_up\\bin\\img\\historico_700x365.png");
        Image origim = historico.getImage();
        Image editar = origim.getScaledInstance(685, 369, Image.SCALE_SMOOTH);
        lblhistorico.setBounds(0, 0, 696, 365);
        ImageIcon imgfinal = new ImageIcon(editar);
        lblhistorico.setIcon(imgfinal);
        HistoricoVendas.getContentPane().add(lblhistorico);

       
    }

		
	

    
}

