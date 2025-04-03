package main.datastructures;

// Author: Ivaylo Kozhuharov



public class MyArrayList<E extends Comparable<E>> {
   
   private E[] list;
   private int capacity;
   private int size;
   public long comparisons;
   
   public MyArrayList() {
      capacity = 16;
      list = (E[]) new Comparable[capacity];
      size = 0;
      comparisons = 0;
   }
   
   public MyArrayList(int capacity) {
      this.capacity = capacity;
      list = (E[]) new Comparable[capacity];
      size = 0;
      comparisons = 0;
   }
   
   public void insert(E item, int index) {
      if(index > size || index < 0) {
         throw new IndexOutOfBoundsException(index + "");
      }
      if(size >= capacity) {
         resize();
      }
      
      for(int br = size; br > index; br--) {
         list[br] = list[br-1];
      }
      
      list[index] = item;
      size++;
      
   }
   
   public E remove(int index) {
      if(index >= size || index < 0) {
         throw new IndexOutOfBoundsException(index + "");
      }
      E removed = list[index];
      for(int br = index; br < size-1; br++) {
         list[br] = list[br+1];
      }
      size--;
      return removed;
   }
   
   public boolean contains(E item) {
      return (indexOf(item) != -1);
   }
   
   public int indexOf(E item) {
      if(item == null) {
         throw new NullPointerException("The item given was a NULL!");
      }
      for(int br = 0; br < size; br++) {
      comparisons++;
         if(0 == item.compareTo(list[br])) {
            return br;
         }
      }
      return -1;
   }
   
   public E replace(E item, int index) {
      if(index >= size || index < 0) {
         throw new IndexOutOfBoundsException(index + "");
      }
      E temp = list[index];
      list[index] = item;
      return temp;
   }
   
   public void swap(int index1, int index2) {
      replace(replace(get(index1), index2), index1);
   }
   
   public E get(int index) {
      if(index >= size || index < 0) {
         throw new IndexOutOfBoundsException(index + "");
      }
      return list[index];
   }
   
   public E set(int index, E item) {
      if(index >= size || index < 0) {
         throw new IndexOutOfBoundsException(index + "");
      }
      list[index] = item;
      return item;
   }
   
   public int size() {
      return size;
   }
   
   public boolean isEmpty() {
      return (size == 0);
   }
   
   public String toString() {
      StringBuilder output = new StringBuilder();
      output.append("[");
      for(int br = 0; br < size; br++) {
         output.append(list[br]);
         if(br+1 < size) {
            output.append(", ");
         }
      }
      output.append("]");
      return output.toString();
   }
   
   private void resize() {
//      System.out.println("\n RESIZE CALLED\n");
      capacity *= 2;
      E[] temp = (E[]) new Comparable[capacity];
      for(int br = 0; br < size; br++) {
         temp[br] = list[br];
      }
      list = temp;
   }
   
   public long comparisons() {
      return comparisons;
   }
   
   int checkCapacity() {
      return capacity;
   }
   
   // SORTING ALGORITHM
   
   public E[] copy() {
      E[] B = list.clone();
      return B;
   }
   
   private void merge(E[] A, E[] B, int start, int middle, int end) {
      
      int midEnd = middle;
      
//      System.out.println("\tMerging: [" + start + ":" + middle + ") and [" + middle + ":" + end + ")");
      
      for(int br = start; br < end; br++) {
//         System.out.println("\t\tComparing: start = " + start + ": " + B[start] + "; middle = " + middle + ": " + B[middle]);
        if(start >= midEnd) {
           A[br] = B[middle];
           middle++;
        }
        else if(middle >= end) {
           A[br] = B[start];
           start++;
        }
        else if(0 < B[start].compareTo(B[middle])) {
           comparisons++;
           A[br] = B[middle];
           middle++;
        }
        else {
           comparisons++;
           A[br] = B[start];
           start++;
        }
      }
      
   }
   
   private void sortInner(E[] A, E[] B, int start, int end) {

      if(end - start <= 1) {
         return;
      }
      
      int middle = (start + end)/2;
      
//      System.out.println("Split: " + start + ", " + middle + ", " + end);

      sortInner(B, A, start, middle);
      sortInner(B, A, middle, end);
      merge(A, B, start, middle, end);
      
   }
   
   public void sort() {
      E[] B = copy();
      sortInner(list, B, 0, size);
   }
}

