class Node {
int data;
Node left, right;
Node(int data) {  
    this.data = data;  
    left = right = null;  
}  
}
class BinarySearchTreeMethods {
Node root = null;
public void insert(int key) {  
    root = insertRec(root, key);  
}  
private Node insertRec(Node node, int key) {  
    if (node == null) {  
        return new Node(key);  
    }  
    if (key < node.data)  
        node.left = insertRec(node.left, key);  
    else if (key > node.data)  
        node.right = insertRec(node.right, key);  
    return node;  
} 
public void inOrder(Node node) {  
    if (node == null) return;  
    inOrder(node.left);  
    System.out.print(node.data + " ");  
    inOrder(node.right);  
}  

public void preOrder(Node node) {  
    if (node == null) return;  
    System.out.print(node.data + " ");  
    preOrder(node.left);  
    preOrder(node.right);  
}  

public void postOrder(Node node) {  
    if (node == null) return;  
    postOrder(node.left);  
    postOrder(node.right);  
    System.out.print(node.data + " ");  
}  

// SEARCH
public boolean search(int key) {  
    return searchRec(root, key);  
}  

private boolean searchRec(Node node, int key) {  
    if (node == null) return false;  
    if (node.data == key) return true;  
    if (key < node.data)  
        return searchRec(node.left, key);  
    else  
        return searchRec(node.right, key);  
}  

// MIN & MAX
public int minvalue() {  
    if (root == null) return -1;  
    Node current = root;  
    while (current.left != null) {  
        current = current.left;  
    }  
    return current.data;  
}  

public int maxvalue() {  
    if (root == null) return -1;  
    Node current = root;  
    while (current.right != null) {  
        current = current.right;  
    }  
    return current.data;  
}  

// Helper: MIN node starting from a given node (used in delete)
private Node minvalue(Node node) {  
    Node current = node;  
    while (current.left != null) {  
        current = current.left;  
    }  
    return current;  
}  

// DELETE
public Node delete(Node node, int key) {  
    if (node == null) return null;  

    if (key < node.data) {  
        node.left = delete(node.left, key);  
    } else if (key > node.data) {  
        node.right = delete(node.right, key);  
    } else {  
        // Node found
        // Case 1: No left child
        if (node.left == null) return node.right;  
        // Case 2: No right child
        else if (node.right == null) return node.left;  
        // Case 3: Two children
        Node min = minvalue(node.right);  
        node.data = min.data;  
        node.right = delete(node.right, min.data);  
    }  
    return node;  
}  


}

public class BinarySearchTree {
public static void main(String[] args) {
BinarySearchTreeMethods bst = new BinarySearchTreeMethods();
    bst.insert(50);  
    bst.insert(30);  
    bst.insert(70);  
    bst.insert(20);  
    bst.insert(40);  
    bst.insert(60);  
    bst.insert(80);
    System.out.println("In-order traversal:");  
    bst.inOrder(bst.root);
    System.out.println("\nPre-order traversal:");  
    bst.preOrder(bst.root);
    System.out.println("\nPost-order traversal:");  
    bst.postOrder(bst.root);  
    System.out.println("\nSearch results:");  
    System.out.println("Searching 30: " + bst.search(30));  
    System.out.println("Searching 90: " + bst.search(90));  
    System.out.println("Minimum value in the BST: " + bst.minvalue());  
    System.out.println("Maximum value in the BST: " + bst.maxvalue());  
    System.out.println("\nDeleting 50...");  
    bst.root = bst.delete(bst.root, 50);System.out.println("In-order traversal after deletion:");  
    bst.inOrder(bst.root);  
}  
}
