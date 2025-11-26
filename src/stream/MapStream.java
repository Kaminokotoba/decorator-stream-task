package stream;

import java.util.function.Function;

public class MapStream<T, R> implements MyStream<R> {
    private MyStream<T> source;
    private Function<T, R> mapper;

    public MapStream(MyStream<T> source, Function<T, R> mapper) {
        this.source = source;
        this.mapper = mapper;
    }

    @Override
    public boolean hasNext() {
        return source.hasNext();
    }

    @Override
    public R next() {
        // Беремо елемент у батька і одразу переробляємо
        return mapper.apply(source.next());
    }
}