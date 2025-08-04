package collections;

import java.util.PriorityQueue;
import java.util.Comparator;
import classesss.Taste;

public class PriorityQueueWithComparator {
    public static void main(String[] args) {
        Comparator<Taste> tasteComparator = new Comparator<Taste>() {
            @Override
            public int compare(Taste t1, Taste t2) {
                return t1.getName().compareTo(t2.getName()); // Alphabetical order
            }
        };

        PriorityQueue<Taste> p = new PriorityQueue<>(tasteComparator);
        p.add(new Taste("PineApple"));
        p.add(new Taste("Orange"));
        p.add(new Taste("Apple"));

        while (!p.isEmpty()) {
            System.out.println(p.poll());
        }
    }
}
