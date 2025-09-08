public class Buffer {
    private final int[] buffer;
    private int count;
    private int in;
    private int out;

    public Buffer(int size) {
        this.buffer = new int[size];
        count = in = out = 0;
    }

    public synchronized void put(int value, String nombreProductor) throws InterruptedException {
        while(count == buffer.length) {
            System.out.println(nombreProductor + " esperando - Buffer LLENO (" + count + "/" + buffer.length + ")");
            wait();
        }

        buffer[in] = value;
        in = (in + 1) % buffer.length;
        count++;

        System.out.println(nombreProductor + " produjo: " + value + " | Buffer: " + count + "/" + buffer.length);
        notifyAll();
    }

    public synchronized int get(String nombreConsumidor) throws InterruptedException {
        while (count == 0) {
            System.out.println(nombreConsumidor + " esperando - Buffer VACIO (" + count + "/" + buffer.length + ")");
            wait();
        }

        int value = buffer[out];
        out = (out + 1) % buffer.length;
        count--;

        System.out.println(nombreConsumidor + " consumio: " + value + " | Buffer: " + count + "/" + buffer.length);
        notifyAll();
        return value;
    }
}