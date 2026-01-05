import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

class MorseCodeTreeTest_STUDENT {

    private MorseCodeTree tree;

    @BeforeEach
    public void setUp() {
        tree = new MorseCodeTree();
        tree.buildTree();
    }

    @Test
    public void testFetchLetter() {
        assertEquals("e", tree.fetchLetter(tree.getRoot(), "."));
        assertEquals("t", tree.fetchLetter(tree.getRoot(), "-"));
        assertEquals("a", tree.fetchLetter(tree.getRoot(), ".-"));
        assertEquals("z", tree.fetchLetter(tree.getRoot(), "--.."));
        assertEquals("q", tree.fetchLetter(tree.getRoot(), "--.-"));
    }

    @Test
    public void testToArrayList() {
        ArrayList<String> list = tree.toArrayList();
        assertTrue(list.contains("a"));
        assertTrue(list.contains("m"));
        assertEquals(26, list.size()); 
    }

    @Test
    public void testPrintTree() {
        String result = tree.printTree().trim();
        String[] words = result.split(" ");
        assertEquals(26, words.length);
        assertEquals("h s v i f u e l r a p w j b d x n c k y t z g q m o", result);
    }

    @Test
    public void testAddNodeAndFetchManually() {
        MorseCodeTree customTree = new MorseCodeTree();
        customTree.setRoot(new TreeNode<>(""));
        customTree.addNode(".-", "X");
        assertEquals("X", customTree.fetchLetter(customTree.getRoot(), ".-"));
    }

    @Test
    public void testGetAndSetRoot() {
        TreeNode<String> node = new TreeNode<>("ROOT");
        tree.setRoot(node);
        assertEquals("ROOT", tree.getRoot().getData());
    }
}
