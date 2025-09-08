public class Main {
    public static void main(String[] args) {
        Buffer buffer = new Buffer(20);

        Productor productor = new Productor(buffer);
        Consumidor consumidor = new Consumidor(buffer);

        productor.start();
        consumidor.start();

    }
}