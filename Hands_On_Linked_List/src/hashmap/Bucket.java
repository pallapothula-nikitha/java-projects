
package hashmap;

public class Bucket {
    private Node[] buckets;
    private int capacity;

    public Bucket(int capacity) {
        this.capacity = capacity;
        buckets = new Node[capacity];
    }

    private int getBucketIndex(int key) {
        return key % capacity;
    }

    public void put(int key, String value) {
        int index = getBucketIndex(key);
        Node head = buckets[index];

        // Check if key already exists
        while (head != null) {
            if (head.key == key) {
                head.value = value; // Update existing value
                return;
            }
            head = head.next;
        }

        // Insert new node at the beginning of the bucket
        Node newNode = new Node(key, value, buckets[index]);
        buckets[index] = newNode;
    }

    public String get(int key) {
        int index = getBucketIndex(key);
        Node head = buckets[index];

        while (head != null) {
            if (head.key == key) {
                return head.value;
            }
            head = head.next;
        }

        return null; // Not found
    }

    public void display() {
        for (int i = 0; i < capacity; i++) {
            System.out.print("Bucket " + i + ": ");
            Node head = buckets[i];
            while (head != null) {
                System.out.print("[" + head.key + ", " + head.value + "] -> ");
                head = head.next;
            }
            System.out.println("null");
        }
    }
}
