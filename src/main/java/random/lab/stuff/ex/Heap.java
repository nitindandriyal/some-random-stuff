package random.lab.stuff.ex;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Heap {
    List<Node> objects = new ArrayList<>();

    Node allocate(int id) {
        Node obj = new Node(id);
        objects.add(obj);
        return obj;
    }

    void mark(Node root) {
        if (root == null || root.marked) return;
        root.marked = true;
        for (Node ref : root.references) {
            mark(ref);
        }
    }

    void sweep() {
        Iterator<Node> it = objects.iterator();
        while (it.hasNext()) {
            Node obj = it.next();
            if (!obj.marked) {
                System.out.println("Collecting object " + obj.id);
                it.remove();
            } else {
                // Reset for next GC cycle
                obj.marked = false;
            }
        }
    }

    void gc(List<Node> roots) {
        // Mark phase
        for (Node root : roots) {
            mark(root);
        }
        // Sweep phase
        sweep();
    }
}
