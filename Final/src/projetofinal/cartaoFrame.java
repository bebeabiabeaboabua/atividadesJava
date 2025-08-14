package projetofinal;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JTextArea;
import javax.swing.JCheckBox;
import javax.swing.JSeparator;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JList;
import javax.swing.border.BevelBorder;
import javax.swing.AbstractListModel;
import javax.swing.DefaultListModel;

import java.awt.Font;
import java.awt.Image;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JMenu;
import java.awt.Color;
import javax.swing.JPasswordField;
import javax.swing.JScrollBar;
import javax.swing.JToggleButton;

import javax.sound.sampled.*;
import java.io.*;
import javax.swing.JProgressBar;


public class cartaoFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textNome;
	private Clip clip;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					cartaoFrame frame = new cartaoFrame();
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
	public cartaoFrame() {
		setTitle("carao de visita nugget");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 741, 609);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("menu");
		menuBar.add(mnNewMenu);
		
		JMenu mnNewMenu_1 = new JMenu("help");
		menuBar.add(mnNewMenu_1);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(254, 240, 207));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel tituloCartao = new JLabel("aniversqario do gdagdegdagda o");
		tituloCartao.setFont(new Font("Comic Sans MS", Font.BOLD, 27));
		tituloCartao.setBounds(34, 0, 532, 39);
		contentPane.add(tituloCartao);
		
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon(cartaoFrame.class.getResource("/projetofinal/nugget.png")));
		lblNewLabel.setBounds(-93, 52, 439, 370);
		contentPane.add(lblNewLabel);
		
		
		JTextArea textoExperimentar = new JTextArea();
		textoExperimentar.setEditable(false);
		textoExperimentar.setText("venha experimentar um delicioso nugget");
		textoExperimentar.setBounds(377, 56, 280, 39);
		contentPane.add(textoExperimentar);
		
		JLabel vaivir = new JLabel("vai vir ?");
		vaivir.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
		vaivir.setBounds(377, 116, 135, 14);
		contentPane.add(vaivir);
		
		JCheckBox checkVou = new JCheckBox("viou ir sim,/");
		checkVou.setBounds(377, 137, 97, 23);
		contentPane.add(checkVou);
		
		JCheckBox checkQuero = new JCheckBox("quero ir");
		checkQuero.setBounds(377, 154, 97, 23);
		contentPane.add(checkQuero);
		
		JCheckBox checkInfo = new JCheckBox("to info");
		checkInfo.setBounds(377, 180, 97, 23);
		contentPane.add(checkInfo);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(364, 106, 324, 14);
		contentPane.add(separator);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(356, 211, 324, 14);
		contentPane.add(separator_1);
		
		JCheckBox checkNao = new JCheckBox("nao");
		checkNao.setBounds(669, 180, 97, 23);
		checkNao.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        if (checkNao.isSelected()) {
	        		Susto susto = new Susto();
	        		susto.setVisible(true);
	                contentPane.setBackground(Color.RED);
		        } else {
		            contentPane.setBackground(null);
		        }
		    }
		});



		contentPane.add(checkNao);

		
		JLabel empolgafo = new JLabel("o quao empolgafo voce ta ? ");
		empolgafo.setFont(new Font("Comic Sans MS", Font.PLAIN, 11));
		empolgafo.setBounds(366, 230, 223, 14);
		contentPane.add(empolgafo);
		
		JLabel demaise = new JLabel("demaise");
		demaise.setBounds(601, 285, 46, 14);
		contentPane.add(demaise);
		
		JLabel nafa = new JLabel("nafa");
		nafa.setBounds(398, 285, 46, 14);
		contentPane.add(nafa);
		
		JSeparator separator_1_1 = new JSeparator();
		separator_1_1.setBounds(356, 310, 324, 14);
		contentPane.add(separator_1_1);
		
		JLabel nombre = new JLabel("registre seu nombre");
		nombre.setBounds(366, 321, 156, 14);
		contentPane.add(nombre);
		
		textNome = new JTextField();
		textNome.setBounds(377, 346, 513, 20);
		contentPane.add(textNome);
		textNome.setColumns(10);
		
		
		// Cria o modelo dinâmico para a lista
		DefaultListModel<String> modeloNomes = new DefaultListModel<>();
		{
		    // adiciona os nomes iniciais
		    modeloNomes.addElement("pessoas que vao vir:");
		    modeloNomes.addElement("eu");
		    modeloNomes.addElement("atumalaca");
		    modeloNomes.addElement("wenamechinsama");
		}

		// Cria a lista usando o modelo
		JList<String> list = new JList<>(modeloNomes);
		list.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		list.setBounds(540, 377, 148, 160);
		contentPane.add(list);

		// Botão registrar
		JButton btnRegistrar = new JButton("registrar");
		btnRegistrar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        String nome = textNome.getText().trim();
		        if (!nome.isEmpty()) {
		            modeloNomes.addElement(nome); // adiciona no vetor/lista
		            textNome.setText(""); // limpa o campo
		        }
		    }
		});
		btnRegistrar.setBounds(374, 366, 89, 23);
		contentPane.add(btnRegistrar);
		
		// Flag para controlar se a janela já abriu
		final boolean[] sustoAberto = {false};

		JSlider slider = new JSlider(0, 100);
		slider.setValue(50);

		slider.addChangeListener(e -> {
		    if (slider.getValue() < 30 && !sustoAberto[0]) {
		        sustoAberto[0] = true; // marca que abriu

		        // Muda fundo para vermelho
		        contentPane.setBackground(Color.RED);

		        // Cria a janela Susto
		        JFrame sustoFrame = new JFrame("pare por favor");
		        sustoFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		        sustoFrame.setSize(300, 200);
		        sustoFrame.setLocationRelativeTo(null);

		        // Adiciona imagem redimensionada
		        ImageIcon iconOriginal = new ImageIcon(Susto.class.getResource("/projetofinal/susto2.png"));
		        Image imgRedimensionada = iconOriginal.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH);
		        JLabel imgLabel = new JLabel(new ImageIcon(imgRedimensionada));
		        imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
		        sustoFrame.getContentPane().add(imgLabel);

		        // Quando a janela for fechada, permite abrir de novo
		        sustoFrame.addWindowListener(new java.awt.event.WindowAdapter() {
		            @Override
		            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
		                sustoAberto[0] = false;
		                contentPane.setBackground(null); // volta cor ao fechar
		            }
		        });

		        sustoFrame.setVisible(true);
		    } else if (slider.getValue() >= 30) {
		        contentPane.setBackground(null); // volta cor normal se slider subir
		    }
		});



		slider.setBounds(419, 260, 200, 26);
		contentPane.add(slider);
		
		JToggleButton tglbtnNewToggleButton = new JToggleButton("ativar musica");
		tglbtnNewToggleButton.setBounds(475, 15, 121, 23);

		tglbtnNewToggleButton.addActionListener(e -> {
		    if (tglbtnNewToggleButton.isSelected()) {
		        try {
		            if (clip == null || !clip.isOpen()) {
		                AudioInputStream audioStream = AudioSystem.getAudioInputStream(
		                    getClass().getResource("/projetofinal/nugget.wav")
		                );
		                clip = AudioSystem.getClip();
		                clip.open(audioStream);
		            }
		            clip.loop(Clip.LOOP_CONTINUOUSLY); // toca em loop
		        } catch (Exception ex) {
		            ex.printStackTrace();
		            JOptionPane.showMessageDialog(this, "Erro ao tocar música!");
		        }
		    } else {
		        if (clip != null && clip.isRunning()) {
		            clip.stop();
		        }
		    }
		});

		contentPane.add(tglbtnNewToggleButton);


	}
}
