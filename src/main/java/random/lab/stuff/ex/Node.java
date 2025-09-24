package random.lab.stuff.ex;

import java.util.ArrayList;
import java.util.List;

class Node {
    int id;
    boolean marked;
    List<Node> references;

    Node(int id) {
        this.id = id;
        this.references = new ArrayList<>();
        this.marked = false;
    }

    void addReference(Node node) {
        references.add(node);
    }
}
