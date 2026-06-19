import java.util.*;

/** Tree with two pointers.
 * @since 1.8
 */
public class Tnode {

    private String name;
    private Tnode firstChild;
    private Tnode nextSibling;

    Tnode (String name, Tnode firstChild, Tnode nextSibling) {
        this.name = name;
        this.firstChild = firstChild;
        this.nextSibling = nextSibling;
    }

    Tnode (String name) {
        this.name = name;
        this.firstChild = null;
        this.nextSibling = null;
    }

    private void setFirstChild(Tnode firstChild) {
        this.firstChild = firstChild;
    }

    private void setNextSibling(Tnode nextSibling) {
        this.nextSibling = nextSibling;
    }

    @Override
    public String toString() {
        StringBuffer b = new StringBuffer();
        fillingBuffer(b);
        return b.toString();
    }

    private void fillingBuffer (StringBuffer b) {
        b.append(this.name);
        if (this.firstChild != null) {
            b.append("(");
            this.firstChild.fillingBuffer(b);
            b.append(",");
            this.nextSibling.fillingBuffer(b);
            b.append(")");
        }
    }

    public static Tnode buildFromRPN (String pol) {
        if (pol == null || pol.trim().isEmpty()) {
            throw new RuntimeException("Empty expression");
        }
        LinkedList<Tnode> buildingTree = new LinkedList<>();

        String[] parts = pol.trim().split("\\s+");
        for (String part : parts) {
            if ("+-*/".contains(part)) {
                try {
                    Tnode currentNode = new Tnode(part);
                    currentNode.setNextSibling(buildingTree.removeLast());
                    currentNode.setFirstChild(buildingTree.removeLast());
                    buildingTree.add(currentNode);
                } catch (RuntimeException e) {
                    throw new  RuntimeException("Expression \"" + pol + "\" contains too few numbers.");
                }
            } else if (part.equals("DUP")) {
                try {
                    Tnode nodeToCopy = buildingTree.removeLast();
                    buildingTree.add(nodeToCopy);
                    buildingTree.add(nodeToCopy);
                } catch (RuntimeException e) {
                    throw new RuntimeException("Expression \"" + pol + "\" contains too few numbers for operation DUP. Needed at least 1 operant.");
                }
            } else if (part.equals("SWAP")) {
                try {
                    Tnode firstNode = buildingTree.removeLast();
                    Tnode secondNode = buildingTree.removeLast();
                    buildingTree.add(firstNode);
                    buildingTree.add(secondNode);
                } catch (RuntimeException e) {
                    throw new RuntimeException("Expression \"" + pol + "\" contains too few numbers for operation SWAP. Needed at least 2 operants.");
                }
            } else if (part.equals("ROT")) {
                try {
                    Tnode firstNode = buildingTree.removeLast();
                    Tnode secondNode = buildingTree.removeLast();
                    Tnode thirdNode = buildingTree.removeLast();
                    buildingTree.add(secondNode);
                    buildingTree.add(firstNode);
                    buildingTree.add(thirdNode);
                } catch (RuntimeException e) {
                    throw new RuntimeException("Expression \"" + pol + "\" contains too few numbers for operation ROT. Needed at least 3 operants.");
                }
            } else {
                try {
                    double current = Double.parseDouble(part);
                    buildingTree.addLast(new Tnode(part));
                } catch (NumberFormatException e) {
                    throw new RuntimeException("Expression \"" + pol + "\" contains an illegal symbol " + part);
                }
            }
        }

        Tnode root = buildingTree.removeLast();
        if (!buildingTree.isEmpty()) {
            throw new RuntimeException("Expression \"" + pol + "\" contains too many numbers.");
        }
        return root;
    }

    public static void main (String[] param) {
        String rpn = "1 2 + 7 8 - + 1 2 1 + - -";
        System.out.println ("RPN: " + rpn);
        Tnode res = buildFromRPN (rpn);
        System.out.println ("Tree: " + res);
    }
}


