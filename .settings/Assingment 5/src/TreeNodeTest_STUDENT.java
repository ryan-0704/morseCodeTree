import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TreeNodeTest_STUDENT {

    private TreeNode<String> leafNode;
    private TreeNode<String> leftChild;
    private TreeNode<String> rightChild;
    private TreeNode<String> parentNode;

    @BeforeEach
    public void setUp() {
        leafNode = new TreeNode<>("Leaf");
        leftChild = new TreeNode<>("Left");
        rightChild = new TreeNode<>("Right");
        parentNode = new TreeNode<>("Parent", leftChild, rightChild);
    }

    @Test
    public void testDefaultConstructor() {
        TreeNode<String> node = new TreeNode<>();
        assertNull(node.getData());
        assertNull(node.getLeftChild());
        assertNull(node.getRightChild());
    }

    @Test
    public void testSingleArgConstructor() {
        TreeNode<String> node = new TreeNode<>("Data");
        assertEquals("Data", node.getData());
        assertNull(node.getLeftChild());
        assertNull(node.getRightChild());
    }

    @Test
    public void testThreeArgConstructor() {
        assertEquals("Parent", parentNode.getData());
        assertEquals(leftChild, parentNode.getLeftChild());
        assertEquals(rightChild, parentNode.getRightChild());
    }

    @Test
    public void testSetData() {
        leafNode.setData("Updated");
        assertEquals("Updated", leafNode.getData());
    }

    @Test
    public void testSetLeftChild() {
        TreeNode<String> newLeft = new TreeNode<>("NewLeft");
        parentNode.setLeftChild(newLeft);
        assertEquals(newLeft, parentNode.getLeftChild());
    }

    @Test
    public void testSetRightChild() {
        TreeNode<String> newRight = new TreeNode<>("NewRight");
        parentNode.setRightChild(newRight);
        assertEquals(newRight, parentNode.getRightChild());
    }

    @Test
    public void testHasLeftChild() {
        assertTrue(parentNode.hasLeftChild());
        assertFalse(leafNode.hasLeftChild());
    }

    @Test
    public void testHasRightChild() {
        assertTrue(parentNode.hasRightChild());
        assertFalse(leafNode.hasRightChild());
    }

    @Test
    public void testIsLeaf() {
        assertTrue(leafNode.isLeaf());
        assertFalse(parentNode.isLeaf());
    }
}
