package main.datastructures;

import java.util.ArrayList;

public abstract class Node<E extends Comparable<E>> implements Comparable<Node<E>>
{
   
   public Node(E item) {
      if(item == null) {
         throw new NullPointerException();
      }
   }
   
   public abstract E getItem();
   
   public abstract ArrayList<Node<E>> getNeighbors();
   
   public abstract boolean hasEdge(E a);
   
   public abstract Node<E> getNeighbor(E a);
   
   public abstract Node<E> setCurrentTag(int tag);
   
   public abstract int currentTag();

   public abstract int neighborTag(E a);
   
   @Override
   public int compareTo(Node<E> o)
   {
      return this.getItem().compareTo(o.getItem());
   }
   
}
