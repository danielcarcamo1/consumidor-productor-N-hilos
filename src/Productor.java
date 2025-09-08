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
        try{
            for(int i = 1; i <= 10; i++){
                buffer.put(i);
                Thread.sleep(100);
            }

        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}