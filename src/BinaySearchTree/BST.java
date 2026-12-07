package BinaySearchTree;
import Treee.TreeNode;
public class BST {
    static TreeNode insert(TreeNode root, int ele){
        if(root == null){git
            return new TreeNode(ele);
        }
        if(ele < root.data){
            root.left = insert(root,ele);
        }else{
            root.right = insert(root,ele);
        }
        return root;
    }

    @Override
    public String toString() {
        return "BST{}";
    }

    public static void main() {
        int arr[] = {
                15,20,1,4,55,3,27
        };
        TreeNode root = null;
        for (int ele : arr) {
            root = insert(root , ele);
        }


    }
}
