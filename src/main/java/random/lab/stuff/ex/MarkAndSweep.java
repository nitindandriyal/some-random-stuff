package random.lab.stuff.ex;

import java.util.*;

public class MarkAndSweep {
    public static void main(String[] args) {
        Heap heap = new Heap();

        // Allocate some objects
        Node obj1 = heap.allocate(1);
        Node obj2 = heap.allocate(2);
        Node obj3 = heap.allocate(3);
        Node obj4 = heap.allocate(4);

        // Set up references
        obj1.addReference(obj2);
        obj2.addReference(obj3);
        // obj4 is unreferenced

        // Roots
        List<Node> roots = Arrays.asList(obj1);

        System.out.println("Before GC: " + heap.objects.size() + " objects");
        heap.gc(roots);
        System.out.println("After GC: " + heap.objects.size() + " objects");
    }
}
