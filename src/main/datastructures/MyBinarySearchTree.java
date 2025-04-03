package main.datastructures;

import java.util.Iterator;
import java.util.Random;
import java.util.Stack;

// Author: Ivaylo Kozhuharov

public class MyBinarySearchTree<E extends Comparable<E>> implements Iterable<E> {
   
   protected TreeNode root;
   protected int size;
   public long comparisons;
   public Integer rotations;
   private boolean balancing;
   private Random RNGesus;
   
   public MyBinarySearchTree() {
      root = null;
      size = 0;
      comparisons = 0;
      rotations = 0;
      balancing = false;
      RNGesus = new Random();
   }
   
   public MyBinarySearchTree(boolean balancing) {
      root = null;
      size = 0;
      comparisons = 0;
      rotations = 0;
      this.balancing = balancing;
   }
   
   public void add(E item) {
      if(item != null) {
         root = add(item, root);
      }
   }
   
   private TreeNode add(E item, TreeNode subtree) {
      if(subtree == null) {
         subtree = new TreeNode(item);
         size++;
         return subtree;
      }
      
      int comp = item.compareTo((E) subtree.item);
//      comparisons++;
      
      if(comp > 0) {
         subtree.right = add(item, subtree.right);
      }
      else if(comp < 0) {
         subtree.left = add(item, subtree.left);
      }
      else {
         return subtree;
      }
      
      updateHeight(subtree);
      subtree = rebalance(subtree);
      return subtree;
      
   }
   
   public void remove(E item) {
      if(!isEmpty() || item != null) {
         root = remove(item, root);
      }
   }
   
   private TreeNode remove(E item, TreeNode subtree) {
      if(subtree == null) {
         return subtree;
      }
      
//      System.out.println("Looking at TreeNode: " + subtree);
      
      int comp = item.compareTo((E) subtree.item);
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
   private TreeNode remove2(E item, TreeNode subtree, TreeNode target) {
//      System.out.println("Looking at TreeNode: " + subtree);
      if(subtree.left == null) {
         E temp = (E) target.item;
         target.item = subtree.item;
         subtree.item = temp;
         
         return remove(item, subtree);
      }
      
      subtree.left = remove2(item, subtree.left, target); 
      updateHeight(subtree);
      subtree = rebalance(subtree);
      return subtree;
   }
   
   public E find(E item) {
      if(item != null) {
         return find(item, root);
      }
      return null;
   }
   
   private E find(E item, TreeNode subtree) {
      if(subtree == null) {
         comparisons++;
         return null;
      }
      
      int comp = item.compareTo((E) subtree.item);
      comparisons++;
      
      if(comp > 0) {
         return find(item, subtree.right);
      }
      else if(comp < 0) {
         return find(item, subtree.left);
      }
      else {
         return (E) subtree.item;
      }
      
   }
   
   public int height() {
      if(root == null) {
         return -1;
      }
      return root.height;
   }
   
   public int size() {
      return size;
   }
   
   public boolean isEmpty() {
      if(size == 0) {
         return true;
      }
      return false;
   }
   
   protected void updateHeight(TreeNode subtree)
   {
      
      if(subtree.left == null && subtree.right == null) {
         subtree.height = 0;
         subtree.children = 0;
      }
      else if(subtree.left == null) {
         subtree.height = subtree.right.height + 1;
         subtree.children = subtree.right.children + 1;
      }
      else if(subtree.right == null) {
         subtree.height = subtree.left.height + 1;
         subtree.children = subtree.left.children + 1;
      }
      else {
         if(subtree.left.height >= subtree.right.height) {
            subtree.height = subtree.left.height + 1;
         }
         else {
            subtree.height = subtree.right.height + 1;
         }
         subtree.children = subtree.left.children + subtree.right.children + 2;
      }
      
   }
   
   private TreeNode rotateRight(TreeNode node) {
      if(node == null || node.left == null) {
         return node;
      }
      rotations++;
      TreeNode temp = node.left;
      
      //item swap of the two nodes being rotated
      E tempVal = (E) node.item;
      node.item = temp.item;
      temp.item = tempVal;
      
      //disconnect the temp left tree from the main tree 
      node.left = temp.left;
      
      //switch temp child from right to left
      temp.left = temp.right;
      
      //attach the right child of node to temp
      temp.right = node.right;
      
      //attach temp to the right side of node
      node.right = temp;
      
      //update heights
      updateHeight(temp);
      updateHeight(node);
      
      return node;
   }
   
   private TreeNode rotateLeft(TreeNode node) {
      if(node == null || node.right == null) {
         return node;
      }
      
      rotations++;
      TreeNode temp = node.right;
      E tempVal = (E) node.item;
      node.item = temp.item;
      temp.item = tempVal;
      node.right = temp.right;
      temp.right = temp.left;
      temp.left = node.left;
      node.left = temp;
      
      updateHeight(temp);
      updateHeight(node);
      
      return node;
      
   }
   
   protected TreeNode rebalance(TreeNode node) {
      if(!balancing) {
         return node;
      }
      
      int nodeBal = node.balanceFactor();
      
      //Left
      if(nodeBal > 1) {
         
         //Left-Right
         if(node.left.balanceFactor() < 0) {
            node.left = rotateLeft(node.left);
         }
         
         node = rotateRight(node);
      }
      
      //Right
      else if(nodeBal < -1) {
         
         //Right-Left
         if(node.right.balanceFactor() > 0) {
            node.right = rotateRight(node.right);
         }
         
         node = rotateLeft(node);
         
      }
      
      return node;
   }
   
   public E getRandom() {
      if(isEmpty()) {
         return null;
      }
      return get(RNGesus.nextInt(size), root);
   }
   
   public E get(int target) {
      return get(target, root);
   }
   
   private E get(int target, TreeNode subtree) {
      //NULL CHILD CASES
      if(subtree.left == null && subtree.right == null) {
         return subtree.item;
      }
      if(subtree.right == null) {
         if(subtree.left.children + 1 == target) {
            return subtree.item;
         }
         return get(target, subtree.left);
      }
      if(subtree.left == null) {
         if(target == 0) {
            return subtree.item;
         }
         return get((target - 1), subtree.right);
      }
      
      if(subtree.left.children + 1 == target) {
         return subtree.item;
      }
      if(subtree.left.children + 1 > target) {
         return get(target, subtree.left);
      }
      
      target -= (subtree.left.children + 2);
      return get(target, subtree.right);
      
   }
   
   @Override
   public String toString() {
      StringBuilder output = new StringBuilder();
      output.append("[");
      toStrHelper(output, root);
      String outputS = output.toString();
      if(!isEmpty()) {
         outputS = outputS.substring(0, outputS.length()-2);
      }
      outputS += "]";
      return outputS;
   }
   
   private void toStrHelper(StringBuilder output, TreeNode ptr) {
      if(ptr == null) {
         return;
      }
      toStrHelper(output, ptr.left);
      output.append(ptr).append(", ");
      toStrHelper(output, ptr.right);
   }
   
   public String toStringPreOrder() {
      StringBuilder output = new StringBuilder();
      output.append("[");
      toStrHelperPO(output, root);
      String outputS = output.toString();
      if(!isEmpty()) {
         outputS = outputS.substring(0, outputS.length()-2);
      }
      outputS += "]";
      return outputS;
   }
   
   private void toStrHelperPO(StringBuilder output, TreeNode ptr) {
      if(ptr == null) {
         return;
      }
      output.append(ptr).append(", ");
      toStrHelperPO(output, ptr.left);
      toStrHelperPO(output, ptr.right);
   }
   
   public E getRoot() {
      if(isEmpty()) {
         return null;
      }
      return root.item;
   }
   
   //Node helper class that stores the actual data, the references to the two children of this item, and its height
   protected class TreeNode {
      
      public E item;
      public TreeNode left;
      public TreeNode right;
      public int height;
      public int children;
      
      public TreeNode(E item) {
         this.item = item;
         height = 0;
         children = 0;
         left = null;
         right = null;
      }
      
      public int balanceFactor() {
        if(left == null && right == null) {
           return 0;
        }
        if(left == null) {
           return (-1) - right.height;
        }
        if(right == null) {
           return left.height + 1;
        }
        return left.height-right.height;
      }
      
      public String toString() {
         return item.toString() + ":H" + height + ":B" + balanceFactor() + ":C" + children; 
      }
      
   }
   
   @Override
   public Iterator<E> iterator() {
      
      return new Iterator<E>() {
         
         Stack<TreeNode> items = new Stack<TreeNode>();
         
         {
            TreeNode current = root;
            while(current != null) {
               items.push(current);
               current = current.left;
            }
         }
         
         @Override
         public boolean hasNext()
         {
            return !items.isEmpty();
         }

         @Override
         public E next()
         {
            if(!hasNext()) {
               throw new Error("Out of Bounds");
            }
            TreeNode temp = items.pop();
            if(temp.right != null) {
               TreeNode current = temp.right;
               while(current != null) {
                  items.push(current);
                  current = current.left;
               }
            }
            return temp.item;
         }
         
      };
      
   }
   
}
