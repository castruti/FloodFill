public class Fila extends lista {
    private No first;
    private No top;

    @Override
    public void inserir(Pixel p) {
        No novo = new No(p);

        if (isEmpty()) {
            first = top = novo;
        } else {
            top.next = novo;
            top = novo;
        }
    }

    @Override
    public Pixel remover() {
        if (isEmpty()) return null;

        Pixel valor = first.value;
        first = first.next;

        if (first == null) {
            top = null;
        }

        return valor;
    }

    @Override
    public boolean isEmpty() {
        return first == null;
    }
}