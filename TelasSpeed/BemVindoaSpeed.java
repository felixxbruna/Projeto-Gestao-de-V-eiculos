package TelasSpeed;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class BemVindoaSpeed {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BemVindoaSpeed window = new BemVindoaSpeed();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public BemVindoaSpeed() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		
     frame = new JFrame();
				frame.getContentPane().setBackground(new Color(255, 255, 255));
				frame.setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/img/LOGO.png")));
				frame.setBounds(100, 100, 685, 369);
				frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				frame.getContentPane().setLayout(null);
				frame.setVisible(true);
				
				JLabel lblBemVindo = new JLabel("Seja Bem vindo á ");
				lblBemVindo.setBounds(46, 37, 182, 24);
				lblBemVindo.setFont(new Font("Segoe UI Black", Font.BOLD, 17));
				frame.getContentPane().add(lblBemVindo);
				
				JLabel lblbemvindoSpeed = new JLabel("Speed-Up");
				lblbemvindoSpeed.setBounds(129, 63, 152, 35);
				lblbemvindoSpeed.setFont(new Font("Segoe UI Black", Font.BOLD, 25));
				frame.getContentPane().add(lblbemvindoSpeed);
				
				JButton btnFazerlogin = new JButton("Fazer Login");
				btnFazerlogin.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						
						LoginSpeed ls = new LoginSpeed();
						frame.setVisible(false);
					}
				});
				
				btnFazerlogin.setBounds(250, 241, 158, 35);
				btnFazerlogin.setForeground(new Color(255, 255, 255));
				btnFazerlogin.setBackground(new Color(47, 47, 255));
				btnFazerlogin.setFont(new Font("Segoe UI Black", Font.BOLD, 17));
				frame.getContentPane().add(btnFazerlogin);
				
				JLabel lblImagemS = new JLabel("New label");
				lblImagemS.setBounds(334, 10, 100, 84);
				lblImagemS.setBackground(new Color(255, 255, 255));
				lblImagemS.setIcon(new ImageIcon(getClass().getResource("/img/LOGO.png")));
				
				JLabel lblimg_fundo = new JLabel("img_fundo");
				ImageIcon img_fundo = new ImageIcon(getClass().getResource("/img_fundo/img_fundo.jpeg"));
				Image origim = img_fundo.getImage();
				Image editar = origim.getScaledInstance(685, 369, Image.SCALE_SMOOTH);
				ImageIcon imgFinal = new ImageIcon(editar);
				lblimg_fundo.setIcon(imgFinal);
				lblimg_fundo.setBounds(-16, 0, 739, 369);
				frame.getContentPane().add(lblimg_fundo);
				
		}
	}

		
	
