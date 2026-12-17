package Gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Frame;

import javax.swing.JButton;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.util.Random;
import java.awt.event.ActionEvent;

public class FrmBoje extends JFrame {

	private JPanel contentPane;
	private final Random rand=new Random();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmBoje frame = new FrmBoje();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FrmBoje() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 556, 393);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel northpanel = new JPanel();
		contentPane.add(northpanel, BorderLayout.NORTH);
		
		JLabel lbltitle = new JLabel("Forma za bojenje");
		lbltitle.setFont(new Font("Tahoma", Font.PLAIN, 22));
		northpanel.add(lbltitle);
		
		JPanel southpanel = new JPanel();
		contentPane.add(southpanel, BorderLayout.SOUTH);
		
		JButton btnButton = new JButton("Funkcionalnost");
		btnButton.setFont(new Font("Tahoma", Font.PLAIN, 18));
		southpanel.add(btnButton);
		
		JPanel centerpanel = new JPanel();
		contentPane.add(centerpanel, BorderLayout.CENTER);
		GridBagLayout gbl_centerpanel = new GridBagLayout();
		gbl_centerpanel.columnWidths = new int[]{0, 0, 40, 0, 0, 0};
		gbl_centerpanel.rowHeights = new int[]{-13, 0, 0, 0, 20, 0, 20, 0, 0, 0};
		gbl_centerpanel.columnWeights = new double[]{1.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		gbl_centerpanel.rowWeights = new double[]{1.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		centerpanel.setLayout(gbl_centerpanel);
		
		JLabel lblcrvena = new JLabel("crvena");
		lblcrvena.setBackground(Color.WHITE);
		lblcrvena.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		GridBagConstraints gbc_lblcrvena = new GridBagConstraints();
		gbc_lblcrvena.insets = new Insets(0, 0, 5, 5);
		gbc_lblcrvena.gridx = 1;
		gbc_lblcrvena.gridy = 1;
		centerpanel.add(lblcrvena, gbc_lblcrvena);
		
		JButton btncrvena = new JButton("crvena");
		btncrvena.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				centerpanel.setBackground(Color.red);
			}
		});
		btncrvena.setBackground(Color.WHITE);
		btncrvena.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		GridBagConstraints gbc_btncrvena = new GridBagConstraints();
		gbc_btncrvena.fill = GridBagConstraints.HORIZONTAL;
		gbc_btncrvena.insets = new Insets(0, 0, 5, 5);
		gbc_btncrvena.gridx = 3;
		gbc_btncrvena.gridy = 1;
		centerpanel.add(btncrvena, gbc_btncrvena);
		
		JLabel lblplava = new JLabel("plava");
		lblplava.setBackground(Color.WHITE);
		lblplava.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		GridBagConstraints gbc_lblplava = new GridBagConstraints();
		gbc_lblplava.insets = new Insets(0, 0, 5, 5);
		gbc_lblplava.gridx = 1;
		gbc_lblplava.gridy = 3;
		centerpanel.add(lblplava, gbc_lblplava);
		
		JButton btnplava = new JButton("plava");
		btnplava.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				centerpanel.setBackground(Color.blue);
			}
		});
		btnplava.setBackground(Color.WHITE);
		btnplava.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		GridBagConstraints gbc_btnplava = new GridBagConstraints();
		gbc_btnplava.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnplava.insets = new Insets(0, 0, 5, 5);
		gbc_btnplava.gridx = 3;
		gbc_btnplava.gridy = 3;
		centerpanel.add(btnplava, gbc_btnplava);
		
		JLabel lblzuta = new JLabel("zuta");
		lblzuta.setBackground(Color.WHITE);
		lblzuta.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		GridBagConstraints gbc_lblzuta = new GridBagConstraints();
		gbc_lblzuta.insets = new Insets(0, 0, 5, 5);
		gbc_lblzuta.gridx = 1;
		gbc_lblzuta.gridy = 5;
		centerpanel.add(lblzuta, gbc_lblzuta);
		
		JButton btnzuta = new JButton("zuta");
		btnzuta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				centerpanel.setBackground(Color.yellow);
			}
		});
		btnzuta.setBackground(Color.WHITE);
		btnzuta.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		GridBagConstraints gbc_btnzuta = new GridBagConstraints();
		gbc_btnzuta.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnzuta.insets = new Insets(0, 0, 5, 5);
		gbc_btnzuta.gridx = 3;
		gbc_btnzuta.gridy = 5;
		centerpanel.add(btnzuta, gbc_btnzuta);
		
		JLabel lblNewLabel_3 = new JLabel("random");
		lblNewLabel_3.setBackground(Color.WHITE);
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		GridBagConstraints gbc_lblNewLabel_3 = new GridBagConstraints();
		gbc_lblNewLabel_3.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_3.gridx = 1;
		gbc_lblNewLabel_3.gridy = 7;
		centerpanel.add(lblNewLabel_3, gbc_lblNewLabel_3);
		
		JButton btnrandom = new JButton("random");
		btnrandom.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int crvena=rand.nextInt(256);
				int zelena=rand.nextInt(256);
				int plava=rand.nextInt(256);
				Color color=new Color(crvena,zelena,plava);
				centerpanel.setBackground(color);
			}
		});
		btnrandom.setBackground(Color.WHITE);
		btnrandom.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		GridBagConstraints gbc_btnrandom = new GridBagConstraints();
		gbc_btnrandom.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnrandom.insets = new Insets(0, 0, 5, 5);
		gbc_btnrandom.gridx = 3;
		gbc_btnrandom.gridy = 7;
		centerpanel.add(btnrandom, gbc_btnrandom);
	}

}
