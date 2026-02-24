class Node{
    int data;
    Node left, right;
    Node(int data){
        this.data = data;
        left = right = null;
    }
}
class AVL{
    int height(Node N){
        if (N == null)
            return 0;
        return N.height;
    }
    int getBalance(Node N){
        if (N == null)
            return 0;
        return height(N.left) - height(N.right);
    }
    Node rightRotate(Node y){
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        return x;
    }

        

}