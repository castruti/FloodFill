import javax.swing.*;
import java.io.File;
import java.util.Arrays;

public class AnimacaoFrames {
    public static void main(String[] args) {
        File pasta = new File("frames_fila");
        File[] arquivos = pasta.listFiles((dir, nome) -> nome.toLowerCase().endsWith(".png"));

        if (arquivos == null || arquivos.length == 0) {
            System.out.println("Nenhum frame encontrado.");
            return;
        }

        Arrays.sort(arquivos);

        JFrame janela = new JFrame("Animação");
        JLabel label = new JLabel(new ImageIcon(arquivos[0].getAbsolutePath()));

        janela.add(label);
        janela.pack();
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible(true);

        final int[] i = {0};

        Timer timer = new Timer(30, null);

        timer.addActionListener(e -> {
            label.setIcon(new ImageIcon(arquivos[i[0]].getAbsolutePath()));
            i[0]++;

            if (i[0] >= arquivos.length) {
                timer.stop();
            }
        });

        timer.start();
    }
}