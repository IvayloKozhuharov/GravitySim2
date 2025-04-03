package main.datastructures;

public class NodeBST<T extends Comparable<T>> extends MyBinarySearchTree<Node<T>>
{
   
   public NodeBST() {
      super();
   }
   
   public NodeBST(boolean balance) {
      super(balance);
   }
   
   public void removeByItem(T item) {
      if(!isEmpty() || item != null) {
         root = remove(item, root);
      }
   }
   
   private TreeNode remove(T item, TreeNode subtree) {
      if(subtree == null) {
         return subtree;
      }
      
//      System.out.println("Looking at Node: " + subtree);
      
      int comp = item.compareTo(subtree.item.getItem());
//      comparisons++;
      
      if(comp > 0) {
         subtree.right = remove(item, subtree.right);
      }
      else if(comp < 0) {
         subtree.left = remove(item, subtree.left);
      }
      else {
         if(subtree.left == null && subtree.right == null) {
            size--;
            return null;
         }
         if(subtree.left == null) {
            size--;
            return subtree.right;
         }
         if(subtree.right == null) {
            size--;
            return subtree.left;
         }
         
         subtree.right = remove2(item, subtree.right, subtree);
         
      }
      
      updateHeight(subtree);
      subtree = rebalance(subtree);
      return subtree;
      
   }
   
   //This is a helper method that does the swapping between the item to be removed and the smallest member of the right subtree
   private TreeNode remove2(T item, TreeNode subtree, TreeNode target) {
//      System.out.println("Looking at Node: " + subtree);
      if(subtree.left == null) {
         Node<T> temp = target.item;
         target.item = subtree.item;
         subtree.item = temp;
         
         return remove(item, subtree);
      }
      
      subtree.left = remove2(item, subtree.left, target); 
      updateHeight(subtree);
      subtree = rebalance(subtree);
      return subtree;
   }
   
   
   public Node<T> findByItem(T item) {
      if(item != null) {
         return find(item, root);
      }
      throw new NullPointerException();
   }
   
   private Node<T> find(T item, TreeNode subtree) {
      if(subtree == null) {
         comparisons++;
         return null;
      }
      
      int comp = item.compareTo(subtree.item.getItem());
      comparisons++;
      
      if(comp > 0) {
         return find(item, subtree.right);
      }
      else if(comp < 0) {
         return find(item, subtree.left);
      }
      else {
         return subtree.item;
      }
      
   }
   
}
