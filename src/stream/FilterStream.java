package stream;

import java.util.NoSuchElementException;
import java.util.function.Predicate;

public class FilterStream<T> implements MyStream<T> {
    private MyStream<T> source;
    private Predicate<T> predicate;

    // Змінні для збереження знайденого елемента
    private T nextItem;
    private boolean nextItemFound = false;

    public FilterStream(MyStream<T> source, Predicate<T> predicate) {
        this.source = source;
        this.predicate = predicate;
    }

    @Override
    public boolean hasNext() {
        if (nextItemFound) {
            return true;
        }

        // Крутимо цикл, поки не знайдемо підходящий елемент у джерелі
        while (source.hasNext()) {
            T candidate = source.next();
            if (predicate.test(candidate)) {
                nextItem = candidate;
                nextItemFound = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        nextItemFound = false; // Скидаємо прапорець, бо віддаємо елемент
        return nextItem;
    }
}