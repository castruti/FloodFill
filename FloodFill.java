import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class FloodFill {

    private static final int NOVA_COR = (255 << 24) | (246 << 16) | (207 << 8) | 87;
    private int contadorFrames;

    //chama o metodo principal "preencher" para usar pilha
    public void preencherComPilha(BufferedImage imagem, int xInicial, int yInicial, String pastaFrames) {
        contadorFrames = 0;
        preencher(imagem, xInicial, yInicial, pastaFrames, new Pilha());
    }

    //chama o metodo principal "preencher" para usar fila
    public void preencherComFila(BufferedImage imagem, int xInicial, int yInicial, String pastaFrames) {
        contadorFrames = 0;
        preencher(imagem, xInicial, yInicial, pastaFrames, new Fila());
    }

    //confere se o pixel esta dentro das dimensoes da imagem
    private boolean posicaoValida(BufferedImage imagem, int x, int y) {
        return x >= 0 && y >= 0 && x < imagem.getWidth() && y < imagem.getHeight();
    }

    //confere se duas cores sao parecidas dentro de uma tolerancia, para pintar pixels um pouco fora do tom exato
    private boolean mesmaCor(int cor1, int cor2, int tolerancia) {
        int r1 = (cor1 >> 16) & 255;
        int g1 = (cor1 >> 8) & 255;
        int b1 = cor1 & 255;

        int r2 = (cor2 >> 16) & 255;
        int g2 = (cor2 >> 8) & 255;
        int b2 = cor2 & 255;

        return Math.abs(r1 - r2) <= tolerancia
            && Math.abs(g1 - g2) <= tolerancia
            && Math.abs(b1 - b2) <= tolerancia;
    }

    //salva as imagens
    private void salvarFrame(BufferedImage imagem, String pastaFrames) {
        try {
            File pasta = new File(pastaFrames);
            if (!pasta.exists()) {
                pasta.mkdirs();
            }

            String nomeArquivo = String.format("%s/frame_%05d.png", pastaFrames, contadorFrames++);
            ImageIO.write(imagem, "png", new File(nomeArquivo));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //metodo principal que realiza a logica para pintar o pixel
    private void preencher(BufferedImage imagem, int xInicial, int yInicial, String pastaFrames, lista estrutura) {
        if (!posicaoValida(imagem, xInicial, yInicial)) {
            return;
        }

        int corOriginal = imagem.getRGB(xInicial, yInicial);

        int passos = 0;
        int tolerancia = 120;

        estrutura.inserir(new Pixel(xInicial, yInicial));

        while (!estrutura.isEmpty()) {
            Pixel atual = estrutura.remover();

            if (!posicaoValida(imagem, atual.x, atual.y)) {
                continue;
            }

            int corAtual = imagem.getRGB(atual.x, atual.y);

            if (corAtual == NOVA_COR) {
                continue;
            }

            if (!mesmaCor(corAtual, corOriginal, tolerancia)) {
                continue;
            }

            imagem.setRGB(atual.x, atual.y, NOVA_COR);
            passos++;

            if (passos % 1000 == 0) {
                salvarFrame(imagem, pastaFrames);
            }

            estrutura.inserir(new Pixel(atual.x + 1, atual.y));
            estrutura.inserir(new Pixel(atual.x - 1, atual.y));
            estrutura.inserir(new Pixel(atual.x, atual.y + 1));
            estrutura.inserir(new Pixel(atual.x, atual.y - 1));
        }
    }
}