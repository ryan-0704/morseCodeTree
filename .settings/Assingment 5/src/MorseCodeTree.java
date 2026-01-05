import java.util.ArrayList;

public class MorseCodeTree implements ConverterTreeInterface<String> {
	TreeNode<String> root;

	public MorseCodeTree() {
		root = null;
	}

	@Override
	public TreeNode<String> getRoot() {
		// TODO Auto-generated method stub
		return root;
	}

	@Override
	public void setRoot(TreeNode<String> newNode) {
		// TODO Auto-generated method stub
		root = newNode;

	}

	@Override
	public void addNode(TreeNode<String> root, String code, String letter) {
		// TODO Auto-generated method stub
		if (code.length() == 0) {
			root.setData(letter);
			return;
		}
		TreeNode<String> next;

		if (code.charAt(0) == '.') {
			if (root.getLeftChild() == null) {
				root.setLeftChild(new TreeNode<String>());
			}
			next = root.getLeftChild();
		} else {
			if (root.getRightChild() == null) {
				root.setRightChild(new TreeNode<String>());
			}
			next = root.getRightChild();
		}
		addNode(next, code.substring(1), letter);

	}

	public void addNode(String code, String letter) {
		addNode(root, code, letter);
	}

	@Override
	public String fetchLetter(TreeNode<String> root, String code) {
		// TODO Auto-generated method stub
		if (code.length() != 0) {

			TreeNode<String> next;

			if (code.charAt(0) == '.') {
				next = root.getLeftChild();
			} else {
				next = root.getRightChild();
			}

			return fetchLetter(next, code.substring(1));
		} else {
			return root.getData();

		}

	}

	@Override
	public void buildTree() {
		root = new TreeNode<String>("");

		addNode(root, ".-", "a");
		addNode(root, "-...", "b");
		addNode(root, "-.-.", "c");
		addNode(root, "-..", "d");
		addNode(root, ".", "e");
		addNode(root, "..-.", "f");
		addNode(root, "--.", "g");
		addNode(root, "....", "h");
		addNode(root, "..", "i");
		addNode(root, ".---", "j");
		addNode(root, "-.-", "k");
		addNode(root, ".-..", "l");
		addNode(root, "--", "m");
		addNode(root, "-.", "n");
		addNode(root, "---", "o");
		addNode(root, ".--.", "p");
		addNode(root, "--.-", "q");
		addNode(root, ".-.", "r");
		addNode(root, "...", "s");
		addNode(root, "-", "t");
		addNode(root, "..-", "u");
		addNode(root, "...-", "v");
		addNode(root, ".--", "w");
		addNode(root, "-..-", "x");
		addNode(root, "-.--", "y");
		addNode(root, "--..", "z");
	}

	@Override
	public ArrayList<String> toArrayList() {
		// TODO Auto-generated method stub
		ArrayList<String> result = new ArrayList<>();
		traverseInOrder(root, result);
		return result;

	}

	@Override
	public String printTree() {
		// TODO Auto-generated method stub
		String result = "";
		ArrayList<String> arr = new ArrayList<>();

		traverseInOrder(root, arr);
		for (int i = 0; i < arr.size(); i++) {
			result = result + arr.get(i) + " ";
		}
		result.trim();
		return result;

	}

	@Override
	public void traverseInOrder(TreeNode<String> root, ArrayList<String> list) {
		// TODO Auto-generated method stub
		if (root != null) {
			traverseInOrder(root.getLeftChild(), list);
			if (root.getData() != null && root.getData() != "") {
				list.add(root.getData());
			}
			traverseInOrder(root.getRightChild(), list);
		}

	}

}
