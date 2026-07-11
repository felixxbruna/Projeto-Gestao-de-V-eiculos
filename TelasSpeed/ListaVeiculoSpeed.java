package TelasSpeed;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import modell.BancodeDados1;

public class ListaVeiculoSpeed {

    JFrame ListaVeiculoSpeed;
    private DefaultTableModel modeloTabela;
    private JTable tabela;
	BancodeDados1 bd = new BancodeDados1();

    public ListaVeiculoSpeed() {
    	
        initialize();
    }

    private void initialize() {
        ListaVeiculoSpeed = new JFrame();
        ListaVeiculoSpeed.setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/LOGO.png")));
        ListaVeiculoSpeed.setBounds(100, 100, 705, 410);
        ListaVeiculoSpeed.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ListaVeiculoSpeed.getContentPane().setLayout(null);

        // Botão voltar
    	JLabel lblmig_voltar = new JLabel("");
		lblmig_voltar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				InicioSpeed Is = new InicioSpeed();
                Is.InicioSpeed.setVisible(true);
                ListaVeiculoSpeed.setVisible(false);
			}
		});
		
		ImageIcon mig_voltar = new ImageIcon(getClass().getResource("/img/back (1) (1).png"));
		Image origim1 = mig_voltar.getImage();
		Image editar1 = origim1.getScaledInstance(15, 15, Image.SCALE_SMOOTH);
		ImageIcon imgFinal1 = new ImageIcon(editar1);
		lblmig_voltar.setIcon(imgFinal1);
		lblmig_voltar.setBounds(29, 0, 27, 30);
		ListaVeiculoSpeed.getContentPane().add(lblmig_voltar);
		

        // Menus à esquerda
        JLabel lblCadastrarNovoVeiculo = new JLabel("Cadastrar novo veículo");
        lblCadastrarNovoVeiculo.setBounds(35, 114, 158, 14);
        lblCadastrarNovoVeiculo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                CadastrodeVeiculos Cv = new CadastrodeVeiculos();
                Cv.CadastrodeVeiculos.setVisible(true);
                ListaVeiculoSpeed.setVisible(false);
            }
        });
        lblCadastrarNovoVeiculo.setForeground(Color.WHITE);
        lblCadastrarNovoVeiculo.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        ListaVeiculoSpeed.getContentPane().add(lblCadastrarNovoVeiculo);

        JLabel lblListaVeiculos = new JLabel("Ver lista de veículos");
        lblListaVeiculos.setBounds(43, 162, 158, 14);
        lblListaVeiculos.setForeground(Color.WHITE);
        lblListaVeiculos.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        ListaVeiculoSpeed.getContentPane().add(lblListaVeiculos);

        JLabel lblComunicarVenda = new JLabel("Comunicar venda");
        lblComunicarVenda.setBounds(43, 213, 158, 14);
        lblComunicarVenda.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                VendaVeiculoSpeed vs = new VendaVeiculoSpeed();
                vs.VendaVeiculoSpeed.setVisible(true);
                ListaVeiculoSpeed.setVisible(false);
            }
        });
        lblComunicarVenda.setForeground(Color.WHITE);
        lblComunicarVenda.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        ListaVeiculoSpeed.getContentPane().add(lblComunicarVenda);

        JLabel lblEditarVeiculos = new JLabel("Editar veículos");
        lblEditarVeiculos.setBounds(43, 279, 158, 14);
        lblEditarVeiculos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                EditarVeiculos Ev = new EditarVeiculos();
                ListaVeiculoSpeed.setVisible(false);
            }
        });
        lblEditarVeiculos.setForeground(Color.WHITE);
        lblEditarVeiculos.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        ListaVeiculoSpeed.getContentPane().add(lblEditarVeiculos);

        JLabel lblGerenciador = new JLabel("Speed-Up");
        lblGerenciador.setBounds(56, 0, 125, 29);
        lblGerenciador.setForeground(Color.WHITE);
        lblGerenciador.setFont(new Font("Segoe UI Black", Font.BOLD, 19));
        ListaVeiculoSpeed.getContentPane().add(lblGerenciador);

        JLabel lblNewLabel = new JLabel("Lista Veículos");
        lblNewLabel.setBounds(347, -4, 189, 35);
        lblNewLabel.setFont(new Font("Segoe UI Black", Font.BOLD, 23));
        lblNewLabel.setForeground(new Color(0, 74, 173));
        ListaVeiculoSpeed.getContentPane().add(lblNewLabel);

        // ---- TABELA ----
        modeloTabela = new DefaultTableModel(new String[]{"id", "marca", "modelo", "ano_fabricacao"}, 0);
        tabela = new JTable(modeloTabela);
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(250, 50, 420, 250);
        ListaVeiculoSpeed.getContentPane().add(scroll);

        // ---- BOTÕES ----
        JPanel painelBotoes = new JPanel();
        painelBotoes.setBounds(250, 310, 420, 40);
        painelBotoes.setLayout(new FlowLayout());

       
        JButton btnExcluir = new JButton("Excluir");
        JButton btnAtualizar = new JButton("Editar");

       
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnAtualizar);

        ListaVeiculoSpeed.getContentPane().add(painelBotoes);

        // ---- AÇÕES ----
        btnAtualizar.addActionListener(e -> BancodeDados1.carregarTabela(modeloTabela));

        btnExcluir.addActionListener(e -> {
            int linha = tabela.getSelectedRow();
            if (linha != -1) {
                int id = (int) modeloTabela.getValueAt(linha, 0);
                BancodeDados1.excluirVeiculo(id, modeloTabela);
            } else {
                JOptionPane.showMessageDialog(null, "Selecione um veículo para excluir.");
            }
        });
        // Carrega a tabela ao abrir
      
        BancodeDados1.carregarTabela(modeloTabela);

        // ---- FUNDO ----
        JLabel lblimgfundo = new JLabel();
        lblimgfundo.setBounds(0, 0, 689, 371);
        ImageIcon imgfundo = new ImageIcon(getClass().getResource("/img/tela2.jpeg"));
        Image orig = imgfundo.getImage();
        Image edit1 = orig.getScaledInstance(686, 386, Image.SCALE_SMOOTH);
        ImageIcon imgfinal = new ImageIcon(edit1);
        lblimgfundo.setIcon(imgfinal);
        ListaVeiculoSpeed.getContentPane().add(lblimgfundo);
        
        
    }

}




