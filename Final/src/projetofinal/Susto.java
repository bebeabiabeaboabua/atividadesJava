package projetofinal;

import java.awt.EventQueue;
import java.awt.Image;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;

public class Susto extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    // Lista de imagens em ordem
    private static final String[] imagens = {
        "/projetofinal/susto.png",
        "/projetofinal/susto2.png"
    };

    // Índice da próxima imagem a ser mostrada
    private static int indiceAtual = 0;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                new Susto().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Create the frame.
     */
    public Susto() {
        setTitle("Cuidado");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 600, 350);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Pega a imagem atual
        String imagemAtual = imagens[indiceAtual];

        // Incrementa o índice para a próxima vez (volta ao início se passar do final)
        indiceAtual = (indiceAtual + 1) % imagens.length;

        // Carrega e redimensiona a imagem
        ImageIcon iconOriginal = new ImageIcon(getClass().getResource(imagemAtual));
        Image imagemRedimensionada = iconOriginal.getImage().getScaledInstance(600, 300, Image.SCALE_SMOOTH);
        ImageIcon iconRedimensionado = new ImageIcon(imagemRedimensionada);

        // Adiciona ao JLabel
        JLabel sustoLabel = new JLabel(iconRedimensionado);
        sustoLabel.setBounds(0, 0, 600, 300);
        contentPane.add(sustoLabel);
    }
}
