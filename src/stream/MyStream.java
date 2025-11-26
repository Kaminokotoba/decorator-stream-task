package stream;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public interface MyStream<T> {

    boolean hasNext();
    T next();

    // Створюємо початковий стрім з масиву
    static <T> MyStream<T> of(T[] array) {
        return new ArrayStream<>(array);
    }

    // Декоратор: перетворення даних
    default <R> MyStream<R> map(Function<T, R> mapper) {
        return new MapStream<>(this, mapper);
    }

    // Декоратор: фільтрація даних
    default MyStream<T> filter(Predicate<T> predicate) {
        return new FilterStream<>(this, predicate);
    }

    // Операція запускає весь процес
    default List<T> collect() {
        List<T> result = new ArrayList<>();
        while (hasNext()) {
            result.add(next());
        }
        return result;
    }
}