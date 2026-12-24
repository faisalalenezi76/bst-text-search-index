// BST index to manage tokens
class Index {
    BSTNode root;

    // Inserts a token with its filename and line into the BST
    public void insert(String token, String filename, int lineNumber) {
        root = insertRec(root, token, filename, lineNumber);
    }

    // Recursive insert helper
    private BSTNode insertRec(BSTNode node, String token, String filename, int lineNumber) {
        if (node == null) { // new token, create node
            BSTNode newNode = new BSTNode(token);
            newNode.frequency = 1;
            newNode.list.insert(new Node(filename, lineNumber));
            return newNode;
        }
        int cmp = token.compareTo(node.token);
        if (cmp == 0) { // token exists, update it
            node.frequency++;
            node.list.insert(new Node(filename, lineNumber));
        } else if (cmp < 0) { // go left
            node.left = insertRec(node.left, token, filename, lineNumber);
        } else { // go right
            node.right = insertRec(node.right, token, filename, lineNumber);
        }
        return node;
    }

    // Search and print where the token appears
    public void search(String token) {
        BSTNode node = searchRec(root, token);
        if (node == null) {
            System.out.println(0);
        } else {
            System.out.println(node.frequency);
            Node curr = node.list.head;
            while (curr != null) {
                System.out.println(curr.filename + " " + curr.lineNumber);
                curr = curr.next;
            }
        }
    }

    // Recursive search helper
    private BSTNode searchRec(BSTNode node, String token) {
        if (node == null) return null;
        int cmp = token.compareTo(node.token);
        if (cmp == 0) return node;
        else if (cmp < 0) return searchRec(node.left, token);
        else return searchRec(node.right, token);
    }

    // Remove a token completely
    public void remove(String token) {
        root = removeRec(root, token);
    }

    // Recursive remove helper
    private BSTNode removeRec(BSTNode node, String token) {
        if (node == null) return null;
        int cmp = token.compareTo(node.token);
        if (cmp < 0) {
            node.left = removeRec(node.left, token);
        } else if (cmp > 0) {
            node.right = removeRec(node.right, token);
        } else {
            // token found
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            BSTNode minLargerNode = getMin(node.right); // get successor
            node.token = minLargerNode.token;
            node.frequency = minLargerNode.frequency;
            node.list = minLargerNode.list;
            node.right = removeRec(node.right, minLargerNode.token);
        }
        return node;
    }

    // Get minimum value in a subtree
    private BSTNode getMin(BSTNode node) {
        while (node.left != null) node = node.left;
        return node;
    }

    // Print all tokens in sorted order
    public void traverse() {
        inorder(root);
    }

    // Inorder traversal
    private void inorder(BSTNode node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.token + " ");
        inorder(node.right);
    }
}

// One node in the BST
class BSTNode {
    String token; // the word
    int frequency; // how often it appeared
    SList list; // where it appeared
    BSTNode left, right;

    public BSTNode(String token) {
        this.token = token;
        this.frequency = 0;
        this.list = new SList();
    }
}

// Singly linked list for locations
class SList {
    Node head;

    // Add new node at the end
    public void insert(Node newNode) {
        if (head == null) {
            head = newNode;
        } else {
            Node curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = newNode;
        }
    }
}

// Each node stores file and line info
class Node {
    String filename;
    int lineNumber;
    Node next;

    public Node(String filename, int lineNumber) {
        this.filename = filename;
        this.lineNumber = lineNumber;
    }
}

// Main class to handle input and commands
public class Solution {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        Index index = new Index();

        while (sc.hasNext()) {
            try {
                int command = sc.nextInt(); // read command number

                if (command == 1) { // insert files
                    int S = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < S; i++) {
                        String filename = sc.next();
                        int N = sc.nextInt();
                        sc.nextLine();
                        for (int j = 1; j <= N; j++) {
                            String line = sc.nextLine().replaceAll("[^a-zA-Z0-9 ]", "").toLowerCase();
                            String[] tokens = line.split("\\s+");
                            for (String token : tokens) {
                                if (!token.isEmpty()) {
                                    index.insert(token, filename, j);
                                }
                            }
                        }
                    }
                } else if (command == 2) { // search
                    String token = sc.next().toLowerCase();
                    index.search(token);
                } else if (command == 3) { // delete token
                    String token = sc.next().toLowerCase();
                    index.remove(token);
                } else if (command == 4) { // print all
                    index.traverse();
                    System.out.println();
                } else {
                    System.out.println("-1"); // invalid
                }
            } catch (Exception e) {
                System.out.println("-1");
                return;
            }
        }
        sc.close();
    }
}


