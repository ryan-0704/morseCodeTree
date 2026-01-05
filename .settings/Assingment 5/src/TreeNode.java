
public class TreeNode<T> {

    private T data;
    private TreeNode<T> leftChild;   
    private TreeNode<T> rightChild;  


    public TreeNode() {
        this(null);  
    }

    public TreeNode(T dataPortion) {
        this(dataPortion, null, null); 
    }

    public TreeNode(T dataPortion, TreeNode<T> newLeftChild, TreeNode<T> newRightChild) {
        data = dataPortion;
        leftChild = newLeftChild;
        rightChild = newRightChild;
    }


    public T getData() {
        return data;
    }

    public void setData(T newData) {
        data = newData;
    }

    public TreeNode<T> getLeftChild() {
        return leftChild;
    }

    public void setLeftChild(TreeNode<T> newLeftChild) {
        leftChild = newLeftChild;
    }

    public TreeNode<T> getRightChild() {
        return rightChild;
    }

    public void setRightChild(TreeNode<T> newRightChild) {
        rightChild = newRightChild;
    }


    public boolean hasLeftChild() {
        return leftChild != null;
    }

    public boolean hasRightChild() {
        return rightChild != null;
    }

    public boolean isLeaf() {
        return (leftChild == null) && (rightChild == null);
    }
    
   
}