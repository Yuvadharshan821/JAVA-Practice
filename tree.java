class Node{
    int data; Node left; Node right;
    Node(int data){this.data=data; left=right=null;}
}

class BinaryTree{
    Node root;
    BinaryTree(){this.root=null;}

    public void inOrder(Node node){
        if(node==null)return;
        inOrder(node.left);
        System.out.print(node.data+" ");
        inOrder(node.right);
    }
    public void preOrder(Node node){
        if(node==null)return;
        System.out.print(node.data+" ");
        preOrder(node.left);
        preOrder(node.right);
    }
    public void postOrder(Node node){
        if(node==null)return;
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.data+" ");
    }
    public int countNodes(Node node){
        if(node==null)return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }
    public int findingheight(Node node){
        if(node==null)return 0;
        return 1 + Math.max(findingheight(node.left), findingheight(node.right));
    }
    public int sumofnodes(Node node){
        if(node==null)return 0;
        return node.data + sumofnodes(node.left) + sumofnodes(node.right);
    }
    public int sumofleaves(Node node){
        if(node==null)return 0;
        if(node.left==null && node.right==null)return node.data;
        return sumofleaves(node.left) + sumofleaves(node.right);
    }
    public void deleteTree(){
        root = null;
    }
}

public class tree{
    public static void main(String args[]){
        BinaryTree tree=new BinaryTree();
        tree.root=new Node(1);
        tree.root.left=new Node(2);
        tree.root.right=new Node(3);
        tree.root.left.left=new Node(4);
        tree.root.left.right=new Node(5);
        tree.root.right.left=new Node(6);
        tree.root.right.right=new Node(7);

        tree.inOrder(tree.root);
        System.out.println();
        tree.preOrder(tree.root);
        System.out.println();
        tree.postOrder(tree.root);
        System.out.println();
        System.out.println("Total nodes: " + tree.countNodes(tree.root));
        System.out.println("Height of tree: " + tree.findingheight(tree.root));
        System.out.println("Sum of all nodes: " + tree.sumofnodes(tree.root));
        System.out.println("Sum of all leaves: " + tree.sumofleaves(tree.root));
        tree.deleteTree();
        System.out.println("Tree deleted. Root = " + tree.root);
    }
}
