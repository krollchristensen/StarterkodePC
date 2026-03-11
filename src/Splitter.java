public class Splitter extends Thread {
    private final Buffer mainBuffer;
    private final Buffer beerBuffer;
    private final Buffer sodaBuffer;

    public Splitter(Buffer mainBuffer, Buffer beerBuffer, Buffer sodaBuffer) {
        this.mainBuffer = mainBuffer;
        this.beerBuffer = beerBuffer;
        this.sodaBuffer = sodaBuffer;
        setName("Splitter");
    }

    @Override
    public void run() {
        while (true) {
            String bottle = mainBuffer.take();

            if (bottle == null) {
                continue;
            }

            if (bottle.startsWith("øl")) {
                beerBuffer.put(bottle);
                System.out.println("Splitter sendte " + bottle + " til beerBuffer");
            } else if (bottle.startsWith("vand")) {
                sodaBuffer.put(bottle);
                System.out.println("Splitter sendte " + bottle + " til sodaBuffer");
            }

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                interrupt();
                break;
            }
        }
    }
}