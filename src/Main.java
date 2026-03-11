//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Buffer mainBuffer = new Buffer(5);
        Buffer beerBuffer = new Buffer(5);
        Buffer sodaBuffer = new Buffer(5);

        Producer producer = new Producer(mainBuffer);
        Splitter splitter = new Splitter(mainBuffer, beerBuffer, sodaBuffer);

        Consumer beerConsumer = new Consumer("BeerConsumer", beerBuffer);
        Consumer sodaConsumer = new Consumer("SodaConsumer", sodaBuffer);

        producer.start();
        splitter.start();
        beerConsumer.start();
        sodaConsumer.start();
    }
}