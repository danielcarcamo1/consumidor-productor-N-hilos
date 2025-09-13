public class Consumidor extends Thread {
    private final Buffer buffer;
    private final String nombreConsumidor;
    private final int numerosConsumir;

    public Consumidor(Buffer buffer, String nombre, int numerosConsumir) {
        this.buffer = buffer;
        this.nombreConsumidor = nombre;
        this.numerosConsumir = numerosConsumir;
        this.setName(nombre);
    }

    @Override
    public void run() {
        try {
            int totalConsumido = 0;
            while (totalConsumido < numerosConsumir) {
                int valor = buffer.get(nombreConsumidor);
                totalConsumido++;
                Thread.sleep((long) (Math.random() * 5));
            }
            System.out.println(nombreConsumidor + " nombreConsumidor completo el trabajo");

        } catch (InterruptedException e) {
            System.out.println(nombreConsumidor + " trabajo interrumpido");
            Thread.currentThread().interrupt();
        }
    }
}
