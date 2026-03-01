import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;

public class HomeworkW5Test {

    @Test
    public void testSearch13() {
        TreeNode root = buildTree();
        List<Integer> expected = Arrays.asList(15, 6, 7, 13);
        assertEquals(expected, HomeworkW5.bstSearchTrace(root, 13));
    }

    @Test
    public void testSearch14() {
        TreeNode root = buildTree();
        List<Integer> expected = Arrays.asList(15, 6, 7, 13);
        assertEquals(expected, HomeworkW5.bstSearchTrace(root, 14));
    }

    private TreeNode buildTree() {
        TreeNode root = new TreeNode(15);
        root.left = new TreeNode(6);
        root.right = new TreeNode(18);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(7);

        root.right.left = new TreeNode(17);
        root.right.right = new TreeNode(20);

        root.left.left.left = new TreeNode(2);
        root.left.left.right = new TreeNode(4);

        root.left.right.right = new TreeNode(13);
        root.left.right.right.left = new TreeNode(9);

        return root;
    }
}