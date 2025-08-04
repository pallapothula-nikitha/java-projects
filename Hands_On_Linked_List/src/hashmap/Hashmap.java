package hashmap;

public class Hashmap {
    public static void main(String[] args) {
        Bucket map = new Bucket(3); // 3 buckets
        map.put(1, "First");
        map.put(2, "Second");
        map.put(3, "Third");
        map.put(4, "Fourth");
        map.put(5, "Fifth");

        map.display();

        System.out.println("Get key 3: " + map.get(3));
        System.out.println("Get key 6: " + map.get(6)); // Should return null
    }
}
