public class Main {
    public static void main(String[] args) {
        final int TAMANO_BUFFER = 5;
        final int TOTAL_NUMEROS = 20;
        final int NUM_PRODUCTORES = 5;
        final int NUM_CONSUMIDORES = 5;

        Buffer buffer = new Buffer(TAMANO_BUFFER);

        int numerosPorProductor = TOTAL_NUMEROS / NUM_PRODUCTORES;
        int numerosPorConsumidor = (int) Math.ceil((double) TOTAL_NUMEROS / NUM_CONSUMIDORES);

        System.out.println("Inicio de Simulacion");
        System.out.println("======================");
        System.out.println("Tamano Buffer: " + TAMANO_BUFFER);
        System.out.println("Total numeros a producir: " + TOTAL_NUMEROS);
        System.out.println("Productores: " + NUM_PRODUCTORES);
        System.out.println("Consumidores: " + NUM_CONSUMIDORES);
        System.out.println("======================");

        Productor[] productores = new Productor[NUM_PRODUCTORES];
        for (int i = 0; i < NUM_PRODUCTORES; i++) {
            productores[i] = new Productor(buffer, "Productor - " + (i+1), numerosPorProductor);
        }

        Consumidor[] consumidores = new Consumidor[NUM_CONSUMIDORES];
        for (int i = 0; i < NUM_CONSUMIDORES; i++) {
            consumidores[i] = new Consumidor(buffer, "Consumidor - " + (i+1), numerosPorConsumidor);
        }

        for(Productor productor : productores) {
            productor.start();
        }
        for(Consumidor consumidor : consumidores) {
            consumidor.start();
        }
        try {
            for (Productor productor : productores) {
                productor.join();
            }
            for (Consumidor consumidor : consumidores) {
                consumidor.join();
            }

            System.out.println("Simulacion Finalizada.");
        } catch (InterruptedException e) {
            System.out.println("Simulacion Interrumpida.");
            Thread.currentThread().interrupt();
        }

    }
}