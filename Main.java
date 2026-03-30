import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class Main {
    public static void main(String[] args) {
        try {
            FloodFill floodFill = new FloodFill();

            int xInicial = 400;
            int yInicial = 700;

            BufferedImage imagemPilha = ImageIO.read(new File("entrada.png"));
            floodFill.preencherComPilha(imagemPilha, xInicial, yInicial, "frames_pilha");
            ImageIO.write(imagemPilha, "png", new File("resultado_pilha.png"));

            BufferedImage imagemFila = ImageIO.read(new File("entrada.png"));
            floodFill.preencherComFila(imagemFila, xInicial, yInicial, "frames_fila");
            ImageIO.write(imagemFila, "png", new File("resultado_fila.png"));

            System.out.println("Pilha e fila concluídos.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}