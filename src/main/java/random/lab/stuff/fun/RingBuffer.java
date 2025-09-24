package random.lab.stuff.fun;

class RingBuffer<T> {
    private final Object[] buffer;
    private final int capacity;
    private final int mask; // for fast wrap-around
    private int head = 0;   // next write index
    private int tail = 0;   // next read index
    private int size = 0;

    public RingBuffer(int capacity) {
        if (Integer.bitCount(capacity) != 1) {
            throw new IllegalArgumentException("Capacity must be a power of two");
        }
        this.capacity = capacity;
        this.buffer = new Object[capacity];
        this.mask = capacity - 1; // since capacity is power of two
    }

    // Push element into buffer (overwrites oldest if full)
    public void push(T value) {
        buffer[head] = value;
        head = (head + 1) & mask; // wrap with bitmask
        if (size == capacity) {
            // overwrite oldest, move tail forward
            tail = (tail + 1) & mask;
        } else {
            size++;
        }
    }

    // Pop element from buffer
    @SuppressWarnings("unchecked")
    public T pop() {
        if (size == 0) {
            throw new RuntimeException("Buffer is empty");
        }
        T value = (T) buffer[tail];
        buffer[tail] = null; // optional, helps GC
        tail = (tail + 1) & mask; // wrap with bitmask
        size--;
        return value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int getSize() {
        return size;
    }
}


