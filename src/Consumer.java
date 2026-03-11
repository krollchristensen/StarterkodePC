public class Consumer extends Thread {
    private final Buffer buffer;

    public Consumer(String name, Buffer buffer) {
        super(name);
        this.buffer = buffer;
    }

    @Override
    public void run() {
        while (true) {
            String bottle = buffer.take();

            if (bottle != null) {
                System.out.println(getName() + " behandlede: " + bottle);
            }

            try {
                Thread.sleep(700);
            } catch (InterruptedException e) {
                interrupt();
                break;
            }
        }
    }
}