public class Productor extends Thread {
    private final Buffer buffer;
    private final String nombreProductor;
    private final int numerosProducir;

    public Productor(Buffer buffer, String nombre, int numerosProducir) {
        this.buffer = buffer;
        this.nombreProductor = nombre;
        this.numerosProducir = numerosProducir;
        this.setName(nombre);
    }

    @Override
    public void run() {
        try {
            for(int i = 1; i <= numerosProducir; i++) {
                int valor = i;
                buffer.put(valor, nombreProductor);
                Thread.sleep((long)(Math.random() * 5));
            }
            System.out.println(nombreProductor + " completo su trabajo");
        } catch (InterruptedException e) {
            System.out.println(nombreProductor + " fue interrumpido");
            Thread.currentThread().interrupt();
        }
    }
}