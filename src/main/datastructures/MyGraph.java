package main.datastructures;

// Author: Ivaylo Kozhuharov

import java.util.ArrayList;
import java.util.Iterator;

public class MyGraph <E extends Comparable<E>> implements Iterable<E>, NavigableGraph<E>
{
   
   private NodeBST<E> nodes;
   private int expectedEdges = 16;
   
   public MyGraph() {
      nodes = new NodeBST<E>(true);
   }
   
   public MyGraph(int expectedEdges) {
      nodes = new NodeBST<E>(true);
      this.expectedEdges = expectedEdges;
   }
   
   
   
   
   //NODE METHODS
   public boolean addNode(E node) {
      
      if(node == null) {
         return false;
      }
      
      GraphNode tempNode = new GraphNode(node);
      
      int oldSize = nodes.size();
      
      nodes.add(tempNode);
      
      if(oldSize < nodes.size()) {
         return true;
      }
      return false;
      
   }
   
   public E hasNode(E node) {
      if(node == null) {
         return null;
      }
      Node<E> tempNode = nodes.findByItem(node);
      if(tempNode == null) {
         return null;
      }
      return tempNode.getItem();
   }
   
   public E removeNode(E node) {
      if(node == null) {
         return null;
      }
      
      GraphNode tempNode = (GraphNode) nodes.findByItem(node);
      
      if(tempNode == null) {
         return null;
      }
      
      for(Node<E> tempNeighbor : tempNode.getNeighbors()) {
         ((GraphNode) tempNeighbor).removeNeighbor(tempNode);
      }
      
      nodes.remove(tempNode);
      
      return tempNode.getItem();
      
   }
   
   
   
   
   //EDGE METHODS
   
   class Edge {
      GraphNode tempA;
      GraphNode tempB;
      
      public Edge(E a, E b) {
         if(a == null || b == null) {
            throw new NullPointerException();
         }
         tempA = (GraphNode) nodes.findByItem(a);
         tempB = (GraphNode) nodes.findByItem(b);
         if(tempA == null || tempB == null) {
            throw new NullPointerException();
         }
      }
      
      public boolean exists() {
         return (tempA.getNeighbor(tempB.getItem()) != null);
      }
      
      public void connect() {
         if(!exists()) {
            tempA.neighbors.insert(tempB, tempA.neighbors.size());
            tempB.neighbors.insert(tempA, tempB.neighbors.size());
         }
      }
      
      public void disconnect() {
         if(exists()) {
            tempA.neighbors.remove(tempA.neighbors.indexOf(tempB));
            tempB.neighbors.remove(tempB.neighbors.indexOf(tempA));
         }
      }
      
   }
   
   public boolean addEdge(E a, E b) {
      
      Edge tempEdge = new Edge(a, b);
      
      if(tempEdge.exists()) {
         return false;
      }
      
      tempEdge.connect();
      return true;
      
   }
   
   public boolean hasEdge(E a, E b) {
      
      Edge tempEdge = new Edge(a, b);
      
      return tempEdge.exists();
      
   }
   
   public boolean removeEdge(E a, E b) {
      
      Edge tempEdge = new Edge(a, b);
      
      if(!tempEdge.exists()) {
         return false;
      }
      
      tempEdge.disconnect();
      return true;
      
   }
   
   
   
   public void setAllTags(int tag) {
      Iterator<Node<E>> itr = nodes.iterator();
      
      while(itr.hasNext()) {
         itr.next().setCurrentTag(tag);
      }
   }
   
   
   public E getRandom() {
      return nodes.getRandom().getItem();
   }
   
   
   @Override
   public String toString() {
      return nodes.toString();
   }
   
   
   //Node is a class that holds the value of each node, and a referance to each of its neigbors
   class GraphNode extends Node<E>{
      
      private E item;
      private NodeArrayList<E> neighbors;
      private int tag;
      
      public GraphNode(E item)
      {
         super(item);
         this.item = item;
         neighbors = new NodeArrayList<E>(expectedEdges);
         tag = 0;
      }
      
      @Override
      public String toString() {
         StringBuilder output = new StringBuilder();
         output.append(item).append(" : [");
         for(int br = 0; br < neighbors.size(); br++) {
            output.append(neighbors.get(br).getItem());
            if(br < neighbors.size()-1) {
               output.append(", ");
            }
         }
         output.append("]");
         return output.toString();
      }

      @Override
      public E getItem()
      {
         return item;
      }

      @Override
      public ArrayList<Node<E>> getNeighbors()
      {
         ArrayList<Node<E>> neighborList = new ArrayList<Node<E>>(neighbors.size());
         for(int br = 0; br < neighbors.size(); br++) {
            neighborList.add(neighbors.get(br));
         }
         return neighborList;
      }

      @Override
      public boolean hasEdge(E a)
      {
         return neighbors.containsByItem(a);
      }

      @Override
      public Node<E> getNeighbor(E a)
      {
         for(int br = 0; br < neighbors.size(); br++) {
            Node<E> tempNode = neighbors.get(br);
            if(a.equals(tempNode.getItem())) {
               return tempNode;
            }
         }
         return null;
      }

      @Override
      public Node<E> setCurrentTag(int tag)
      {
         this.tag = tag;
         return this;
      }

      @Override
      public int currentTag()
      {
         return tag;
      }

      @Override
      public int neighborTag(E a)
      {
         return getNeighbor(a).currentTag();
      }

      public Node<E> removeNeighbor(Node<E> neighbor)
      {
         return neighbors.remove(neighbors.indexOf(neighbor));
      }
      
   }
   
   
   
   @Override
   public Iterator<E> iterator()
   {
      
      return new Iterator<E>() {
         
         Iterator<Node<E>> itr = nodes.iterator();
         
         @Override
         public boolean hasNext()
         {
            return itr.hasNext();
         }

         @Override
         public E next()
         {
            return itr.next().getItem();
         }
         
      };
      
   }


   @Override
   public Node<E> getNode(E location)
   {
      return nodes.findByItem(location);
   }
   
   
}
