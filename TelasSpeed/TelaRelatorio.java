/*package TelasSpeed;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

import model.BancodeDados;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TelaRelatorio extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTable tabela;

    @SuppressWarnings("removal")
	public TelaRelatorio() {
        setSize(890, 400);
        setTitle("Relatório de Vendas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);
        getContentPane().setBackground(new Color(0, 79, 173));
        setIconImage(Toolkit.getDefaultToolkit()
                .getImage("C:\\Users\\SENAI - REDE\\Downloads\\LOGO.png"));



        tabela = new JTable();
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(261, 38, 613, 323);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        getContentPane().add(scroll);
        
        
        JLabel lblNewLabel_1 = new JLabel("Speed-Up");
        lblNewLabel_1.setForeground(Color.WHITE);
        lblNewLabel_1.setFont(new Font("Segoe UI Black", Font.BOLD, 19));
        lblNewLabel_1.setBounds(85, 4, 135, 35);
        getContentPane().add(lblNewLabel_1);
        
		JLabel lblRelatorio = new JLabel("Relatorio de Vendas");
		lblRelatorio.setForeground(new Color(0, 79, 173));
		lblRelatorio.setFont(new Font("Segoe UI Black", Font.BOLD, 23));
		lblRelatorio.setBounds(429, 0, 249, 40);
		getContentPane().add(lblRelatorio);
		
		JLabel lblrelatorio = new JLabel("");
		ImageIcon relatorio= new ImageIcon("C:\\Users\\SENAI - REDE\\eclipse-workspace\\TesteSpeed_up\\bin\\img\\relatorio_890x400.png");
		Image origim = relatorio.getImage();
		Image editar = origim.getScaledInstance(890, 400, Image.SCALE_SMOOTH);
		lblrelatorio.setBounds(0, 0, 890, 400);
		ImageIcon imgFinal = new ImageIcon(editar);
		lblrelatorio.setIcon(imgFinal);
		getContentPane().add(lblrelatorio);
		

   
}
*/