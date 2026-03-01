import java.util.*;

class TreeNode {
    int key;
    TreeNode left, right;

    TreeNode(int key) {
        this.key = key;
    }
}

public class HomeworkW5 {

    // Question 1
    public static List<Integer> bstSearchTrace(TreeNode root, Integer k) {

        if (root == null) {
            return new ArrayList<>();
        }

        List<Integer> trace = new ArrayList<>();
        trace.add(root.key);

        if (k != null && root.key == k) {
            return trace;
        }

        List<Integer> childTrace;

        if (k < root.key) {
            childTrace = bstSearchTrace(root.left, k);
        } else {
            childTrace = bstSearchTrace(root.right, k);
        }

        trace.addAll(childTrace);
        return trace;
    }

    // Question 2
    public static void countingSort(char[] arr) {

        int[] freq = new int[26];

        // Count frequency
        for (char c : arr) {
            freq[c - 'A']++;
        }

        System.out.println("Frequency array:");
        System.out.println(Arrays.toString(freq));

        // Cumulative count
        for (int i = 1; i < 26; i++) {
            freq[i] += freq[i - 1];
        }

        System.out.println("Cumulative count array:");
        System.out.println(Arrays.toString(freq));

        char[] output = new char[arr.length];

        for (int i = arr.length - 1; i >= 0; i--) {
            output[freq[arr[i] - 'A'] - 1] = arr[i];
            freq[arr[i] - 'A']--;
        }

        System.out.println("Sorted array:");
        System.out.println(Arrays.toString(output));
    }

    public static void main(String[] args) {

        // Build BST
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

        System.out.println("Search 13:");
        System.out.println(bstSearchTrace(root, 13));

        System.out.println("Search 14:");
        System.out.println(bstSearchTrace(root, 14));

        char[] letters = {'A','A','Z','B','H','K','L','Z','W','X','P'};
        countingSort(letters);
    }
}