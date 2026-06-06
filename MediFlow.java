class Node {
    int patientId;
    int height;
    Node left, right;

    Node(int patientId) {
        this.patientId = patientId;
        height = 1;
    }
}

public class MediFlow {

    Node root;

    int height(Node node) {
        if (node == null)
            return 0;
        return node.height;
    }

    int getBalance(Node node) {
        if (node == null)
            return 0;
        return height(node.left) - height(node.right);
    }

    Node rightRotate(Node y) {
        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    Node insert(Node node, int patientId) {

        if (node == null)
            return new Node(patientId);

        if (patientId < node.patientId)
            node.left = insert(node.left, patientId);
        else if (patientId > node.patientId)
            node.right = insert(node.right, patientId);
        else
            return node;

        node.height = 1 + Math.max(height(node.left),
                                   height(node.right));

        int balance = getBalance(node);

        // LL Rotation
        if (balance > 1 && patientId < node.left.patientId)
            return rightRotate(node);

        // RR Rotation
        if (balance < -1 && patientId > node.right.patientId)
            return leftRotate(node);

        // LR Rotation
        if (balance > 1 && patientId > node.left.patientId) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL Rotation
        if (balance < -1 && patientId < node.right.patientId) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    boolean search(Node node, int patientId) {

        if (node == null)
            return false;

        if (node.patientId == patientId)
            return true;

        if (patientId < node.patientId)
            return search(node.left, patientId);

        return search(node.right, patientId);
    }

    void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.patientId + " ");
            inorder(node.right);
        }
    }

    public static void main(String[] args) {

        MediFlow hospital = new MediFlow();

        int[] patientIds = {
            105, 102, 108, 101, 103, 107, 110
        };

        for (int id : patientIds) {
            hospital.root =
                hospital.insert(hospital.root, id);
        }

        System.out.println("Patient IDs in Sorted Order:");
        hospital.inorder(hospital.root);

        System.out.println("\n");

        int searchId = 107;

        if (hospital.search(hospital.root, searchId))
            System.out.println("Patient ID "
                    + searchId + " Found");
        else
            System.out.println("Patient ID "
                    + searchId + " Not Found");
    }
}