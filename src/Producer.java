public class Producer extends Thread {
    private final Buffer mainBuffer;
    private int counter = 1;

    public Producer(Buffer mainBuffer) {
        this.mainBuffer = mainBuffer;
        setName("Producer");
    }

    @Override
    public void run() {
        while (true) {
            String bottle;

            if (counter % 2 == 0) {
                bottle = "vand" + counter;
            } else {
                bottle = "øl" + counter;
            }

            mainBuffer.put(bottle);
            counter++;

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                interrupt();
                break;
            }
        }
    }
}