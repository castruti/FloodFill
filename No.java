public class No {
    Pixel value;
    No previous;
    No next;

    public No(Pixel value) {
        this.value = value;
        this.previous = null;
        this.next = null;
    }
}