package stream;

// Ітератор по масиву
public class ArrayStream<T> implements MyStream<T> {
    private T[] array;
    private int index = 0;

    public ArrayStream(T[] array) {
        this.array = array;
    }

    @Override
    public boolean hasNext() {
        return index < array.length;
    }

    @Override
    public T next() {
        return array[index++];
    }
}