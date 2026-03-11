import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Buffer {
    private final Queue<String> queue = new LinkedList<>();
    private final int maxSize;

    private final Lock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public Buffer(int maxSize) {
        this.maxSize = maxSize;
    }

    public void put(String bottle) {
        lock.lock();
        try {
            while (queue.size() == maxSize) {
                System.out.println(Thread.currentThread().getName() + " venter fordi bufferen er fuld");
                notFull.await();
            }

            queue.add(bottle);
            System.out.println(Thread.currentThread().getName() + " lagde i buffer: " + bottle);

            notEmpty.signal();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }

    public String take() {
        lock.lock();
        try {
            while (queue.isEmpty()) {
                System.out.println(Thread.currentThread().getName() + " venter fordi bufferen er tom");
                notEmpty.await();
            }

            String bottle = queue.remove();
            System.out.println(Thread.currentThread().getName() + " tog fra buffer: " + bottle);

            notFull.signal();
            return bottle;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        } finally {
            lock.unlock();
        }
    }
}