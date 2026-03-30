public class Pilha extends lista {
    private No top;

    @Override
    public void inserir(Pixel p) {
        No novo = new No(p);
        novo.previous = top;
        top = novo;
    }

    @Override
    public Pixel remover() {
        if (isEmpty()) return null;

        Pixel value = top.value;
        top = top.previous;
        return value;
    }

    @Override
    public boolean isEmpty() {
        return top == null;
    }
}