class LRUCache {
    private int capacity;
    private Map<Integer, Integer> map;
    private Queue<Integer> queue;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.queue = new ArrayDeque<>();
    }

    public int get(int key) {
        int value = map.getOrDefault(key, -1);
        if (value == -1) {
            return -1;
        }
        queue.remove(key);
        queue.offer(key);
        return value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            queue.remove(key);
        } else if (map.size() == capacity) {
            map.remove(queue.poll());
        }
        map.put(key, value);
        queue.offer(key);
    }
}
