package projetofinal;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import javax.swing.JToolBar;
import javax.swing.JTabbedPane;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JMenu;
import javax.swing.JCheckBox;
import java.awt.Canvas;
import java.awt.Button;
import javax.swing.JSplitPane;
import java.awt.GridLayout;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import java.awt.FlowLayout;
import javax.swing.JSeparator;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import java.awt.Choice;
import java.awt.Color;

import javax.swing.JComboBox;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import calculadora.Tela2;

import javax.swing.JRadioButton;
import javax.swing.JEditorPane;
import java.awt.Panel;
import javax.swing.JSlider;
import javax.swing.ImageIcon;
import javax.swing.JFormattedTextField;
import java.awt.event.*;
import javax.swing.*;


public class ProjetoFinal {

	private JFrame frame;
	private JTable tabela;
	private JPanel Panel;
	private JScrollPane scrollPane;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProjetoFinal window = new ProjetoFinal();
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
	public ProjetoFinal() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 871, 691);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JMenuBar menuBar = new JMenuBar();
		frame.setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("Arquivo");
		menuBar.add(mnNewMenu);
		
		JCheckBox chckbxMsg = new JCheckBox("Abrir Mensagem");
		chckbxMsg.addActionListener(e -> {
		    JOptionPane.showMessageDialog(null, "Pop up de mensagem.");
		});
		mnNewMenu.add(chckbxMsg);
		
		JCheckBox chckbxCartao = new JCheckBox("Abrir Cartão de Visita");
		mnNewMenu.add(chckbxCartao);
		chckbxCartao.addActionListener(e -> {
		    if (chckbxCartao.isSelected()) {
        		cartaoFrame cartaoFrame = new cartaoFrame();
				cartaoFrame.setVisible(true);
		    }
		});
		
		JMenu mnNewMenu_1 = new JMenu("Ajuda");
		menuBar.add(mnNewMenu_1);
		frame.getContentPane().setLayout(null);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 185, 835, 33);
		frame.getContentPane().add(separator);
		
		JLabel lblMensagem = new JLabel("Mensagem");
		lblMensagem.setBounds(36, 73, 211, 14);
		
		frame.getContentPane().add(lblMensagem);
		
		JTextArea textMensagem = new JTextArea();
		textMensagem.setBounds(36, 98, 260, 50);
		frame.getContentPane().add(textMensagem);
		
		JComboBox coresTabela = new JComboBox();
		coresTabela.setModel(new DefaultComboBoxModel(new String[] {"Selecione uma cor para a tabela", "Rosa", "Vermelho", "Azul", "Amarelo", "Verde"}));
		coresTabela.setBounds(566, 149, 260, 22);
		frame.getContentPane().add(coresTabela);
		
		
		tabela = new JTable();
		tabela.setModel(new DefaultTableModel(
				new Object[][] {
						{ "1", "Bias" },
						{ "2", "julia" },
						{ "3", "anderson" },
						{ "4", "amabike"},
				},
				new String[] {
						"Coluna 1", "Coluna 2"
				}
		));
 
		Panel = new JPanel();
		Panel.setLayout(null); 
		Panel.setBounds(513, 25, 300, 100); 
		frame.getContentPane().add(Panel);

		scrollPane = new JScrollPane(tabela);
		scrollPane.setBounds(0, 0, 293, 96); 
		Panel.add(scrollPane);
		
		coresTabela.addActionListener(e -> {
			String corSelecionada = (String) coresTabela.getSelectedItem();
			Color cor = Color.WHITE;
 
			switch (corSelecionada) {
				case "Azul":
					cor = Color.BLUE;
					break;
				case "Verde":
					cor = Color.GREEN;
					break;
				case "Amarelo":
					cor = Color.YELLOW;
					break;
				case "Vermelho":
					cor = Color.RED;
					break;
				case "Rosa":
				    cor = Color.PINK;
				    break;
			}
 
			tabela.setBackground(cor);
			scrollPane.getViewport().setBackground(cor);
		});	
		
		JCheckBox chckbxJornal = new JCheckBox("Jornal");
		chckbxJornal.setBounds(32, 237, 97, 23);
		frame.getContentPane().add(chckbxJornal);
		
		JCheckBox chckbxRevista = new JCheckBox("Revista");
		chckbxRevista.setBounds(32, 278, 97, 23);
		frame.getContentPane().add(chckbxRevista);
		
		JCheckBox chckbxCD = new JCheckBox("CD/DVD");
		chckbxCD.setBounds(32, 325, 97, 23);
		frame.getContentPane().add(chckbxCD);
		
		JButton btnItensSelecionados = new JButton("Itens Selecionados");
		btnItensSelecionados.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				StringBuilder itensSelecionados = new StringBuilder();
				 
		        if (chckbxJornal.isSelected()) {
		            itensSelecionados.append("Jornal\n");
		        }
		        if (chckbxRevista.isSelected()) {
		            itensSelecionados.append("Revista\n");
		        }
		        if (chckbxCD.isSelected()) {
		            itensSelecionados.append("CD/DVD\n");
		        }
 
		        if (itensSelecionados.length() > 0) {
		            JOptionPane.showMessageDialog(null, "Itens selecionados:\n" + itensSelecionados.toString());
		        } else {
		            JOptionPane.showMessageDialog(null, "Nenhum item selecionado.");
		        }
			}
		});
		btnItensSelecionados.setBounds(135, 273, 197, 33);
		frame.getContentPane().add(btnItensSelecionados);

		
		JEditorPane Sexo = new JEditorPane();
		Sexo.setBounds(151, 409, 228, 81);
		frame.getContentPane().add(Sexo);
		
		JRadioButton rdbtnFeminino = new JRadioButton("Feminino");
		rdbtnFeminino.setBounds(36, 411, 109, 23);
		frame.getContentPane().add(rdbtnFeminino);
		
		JRadioButton rdbtnMasculino = new JRadioButton("Masculino");
		rdbtnMasculino.setBounds(36, 437, 109, 23);
		frame.getContentPane().add(rdbtnMasculino);
		
		JButton btnInserir = new JButton("inserir");
		btnInserir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(rdbtnMasculino.isSelected()) {
					Sexo.setText("Homi");
				} else if(rdbtnFeminino.isSelected()) {
					Sexo.setText("Muié");
				}
			}
		});
		btnInserir.setBounds(40, 467, 89, 23);
		frame.getContentPane().add(btnInserir);
		
		
		ButtonGroup grupoSexo = new ButtonGroup();
		grupoSexo.add(rdbtnFeminino);
		grupoSexo.add(rdbtnMasculino);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(10, 521, 835, 33);
		frame.getContentPane().add(separator_1);
		
		JButton btnMostraMensagem = new JButton("Mostra mensagem");
		btnMostraMensagem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String mensagem = textMensagem.getText().trim();
                JOptionPane.showMessageDialog(null, mensagem, "Mensagem", 1);

			}
		});
		btnMostraMensagem.setBounds(31, 149, 197, 23);
		frame.getContentPane().add(btnMostraMensagem);
		
		JButton btnSair = new JButton("sair");
		btnSair.setBounds(737, 565, 89, 23);
        btnSair.addActionListener(e -> System.exit(0));
        frame.getContentPane().add(btnSair);
		frame.getContentPane().add(btnSair);
		
		// Lista 1 com modelo
		DefaultListModel<String> modeloList1 = new DefaultListModel<>();
		modeloList1.addElement("Item 1");
		modeloList1.addElement("Item 2");
		modeloList1.addElement("Item 3");
		modeloList1.addElement("Item 4");

		JList<String> list1 = new JList<>(modeloList1);
		list1.setBounds(415, 229, 191, 237);
		list1.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION); // multi seleção
		frame.getContentPane().add(list1);

		// Lista 2 com modelo
		DefaultListModel<String> modeloList2 = new DefaultListModel<>();
		JList<String> list2 = new JList<>(modeloList2);
		list2.setBounds(637, 229, 191, 237);
		frame.getContentPane().add(list2);

		// Botão confirma
		JButton btnConfirma = new JButton("confirma");
		btnConfirma.setBounds(579, 487, 89, 23);
		btnConfirma.addActionListener(e -> {
			for (String item : list1.getSelectedValuesList()) {
				if (!modeloList2.contains(item)) { // evita duplicatas
					modeloList2.addElement(item);
				}
			}
		});
		frame.getContentPane().add(btnConfirma);
	}
}
