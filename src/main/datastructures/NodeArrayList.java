package main.datastructures;

public class NodeArrayList<T extends Comparable<T>> extends MyArrayList<Node<T>>
{
   
   public NodeArrayList() {
      super();
   }
   
   public NodeArrayList(int capacity) {
      super(capacity);
   }
   
   public boolean containsByItem(T item) {
      return (indexOfItem(item) != -1);
   }
   
   public int indexOfItem(T item) {
      if(item == null) {
         throw new NullPointerException("The item given was a NULL!");
      }
      for(int br = 0; br < super.size(); br++) {
      comparisons++;
         if(0 == item.compareTo(super.get(br).getItem())) {
            return br;
         }
      }
      return -1;
   }
   
}
