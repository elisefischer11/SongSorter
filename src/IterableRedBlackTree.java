import java.util.Iterator;
import java.util.Stack;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;

/**
 * This class extends RedBlackTree into a tree that supports iterating over the values it stores in
 * sorted, ascending order.
 */
public class IterableRedBlackTree<T extends Comparable<T>> extends RedBlackTree<T>
    implements IterableSortedCollection<T> {
  // contains a field that stores the minimum for the iterator, or null if no minimum is set.
  private Comparable<T> min = null;
  // contains a field that stores the maximum for the iterator, or null if no maximum is set.
  private Comparable<T> max = null;

  /**
   * Allows setting the start (minimum) value of the iterator. When this method is called, every
   * iterator created after it will use the minimum set by this method until this method is called
   * again to set a new minimum value.
   * 
   * @param min the minimum for iterators created for this tree, or null for no minimum
   */
  public void setIteratorMin(Comparable<T> min) {
    this.min = min;
  }

  /**
   * Allows setting the stop (maximum) value of the iterator. When this method is called, every
   * iterator created after it will use the maximum set by this method until this method is called
   * again to set a new maximum value.
   * 
   * @param min the maximum for iterators created for this tree, or null for no maximum
   */
  public void setIteratorMax(Comparable<T> max) {
    this.max = max;
  }

  /**
   * Returns an iterator over the values stored in this tree. The iterator uses the start (minimum)
   * value set by a previous call to setIteratorMin, and the stop (maximum) value set by a previous
   * call to setIteratorMax. If setIteratorMin has not been called before, or if it was called with
   * a null argument, the iterator uses no minimum value and starts with the lowest value that
   * exists in the tree. If setIteratorMax has not been called before, or if it was called with a
   * null argument, the iterator uses no maximum value and finishes with the highest value that
   * exists in the tree.
   */
  public Iterator<T> iterator() {
    // contains an iterator method that creates and returns a new iterator object by
    // instantiating the inner class RBTIterator and passing the currently set minimum and maximum
    // to RBTIterator’s constructor.
    RBTIterator<T> itr = new RBTIterator<T>(this.root, min, max);
    return itr;
  }

  /**
   * Nested class for Iterator objects created for this tree and returned by the iterator method.
   * This iterator follows an in-order traversal of the tree and returns the values in sorted,
   * ascending order.
   */
  protected static class RBTIterator<R> implements Iterator<R> {

    // stores the start point (minimum) for the iterator
    Comparable<R> min = null;
    // stores the stop point (maximum) for the iterator
    Comparable<R> max = null;
    // stores the stack that keeps track of the inorder traversal
    Stack<BSTNode<R>> stack = null;

    /**
     * Constructor for a new iterator if the tree with root as its root node, and min as the start
     * (minimum) value (or null if no start value) and max as the stop (maximum) value (or null if
     * no stop value) of the new iterator.
     * 
     * @param root root node of the tree to traverse
     * @param min  the minimum value that the iterator will return
     * @param max  the maximum value that the iterator will return
     */
    public RBTIterator(BSTNode<R> root, Comparable<R> min, Comparable<R> max) {
      this.min = min;
      this.max = max;
      stack = new Stack<BSTNode<R>>();
      buildStackHelper(root);
    }

    /**
     * Helper method for initializing and updating the stack. This method both - finds the next data
     * value stored in the tree (or subtree) that is bigger than or equal to the specified start
     * point (maximum), and - builds up the stack of ancestor nodes that contain values larger than
     * or equal to the start point so that those nodes can be visited in the future.
     * 
     * @param node the root node of the subtree to process
     */
    private void buildStackHelper(BSTNode<R> node) {
      // base case
      if (node == null) {
        return;
      }
      // recursive case 1
      if (min != null &&  min.compareTo(node.getData())>0) {
        buildStackHelper(node.getRight());
      } else {
        // recursive case 2
        stack.push(node);
        buildStackHelper(node.getLeft());
      }
    }

    /**
     * Returns true if the iterator has another value to return, and false otherwise.
     */
    public boolean hasNext() {
      if(stack.empty()) {
        return false;
      }
      //if the stack is empty that means we have no more values to go back to. 
      if(max!=null&&max.compareTo(stack.peek().getData())<0) {
        return false;
      }
      //if the statement above is true then we've reached the max val as 
      //we've already gone through the entire left subtree of the value at the top of the stack when we are coming back to is

      return true;
    }

    /**
     * Returns the next value of the iterator.
     * 
     * @throws NoSuchElementException if the iterator has no more values to return
     */
    public R next() {
      if (!hasNext()) {
        throw new NoSuchElementException("Iterator has no more values to return :( ");
      }
     
        BSTNode<R> curr = stack.pop();
       
        buildStackHelper(curr.getRight());
        
        // add items to stack to remember to visit them after we've gone through their entire left
        // subtree
        return curr.getData();
     
      
    }

  }

  // add tests here
  /**
   * first test on this tree:
   * tree with no duplicates, integer values and no start or stop points 
   * Second test on smae tree in this method:
   * tree with no duplicates, integer values, and a stop point
   * 
   */
  @Test
  public void IterableRedBlackTreeTest1() {
    {
    IterableRedBlackTree<Integer> IRBT = new IterableRedBlackTree<Integer>();
    IRBT.insert(50);
    IRBT.insert(30);
    IRBT.insert(70);
    IRBT.insert(10);
    IRBT.insert(40);
    IRBT.insert(60);
    IRBT.insert(20);
    IRBT.insert(55);
    IRBT.insert(65);
    
      //min and max should both be null so this iterator should iterate through the entire tree
    Iterator<Integer> itr =IRBT.iterator();
    
    if(itr.hasNext()==false) {
      Assertions.fail();
    }
    if(itr.next()!=10) {
      Assertions.fail();
    }
    if(itr.next()!=20) {
      Assertions.fail();
    }
    if(itr.next()!=30) {
      Assertions.fail();
    }
    if(itr.next()!=40) {
      Assertions.fail();
    }
    if(itr.next()!=50) {
      Assertions.fail();
    }
    if(itr.next()!=55) {
      Assertions.fail();
    }
    if(itr.next()!=60) {
      Assertions.fail();
    }
    if(itr.next()!=65) {
      Assertions.fail();
    }
    if(itr.next()!=70) {
      Assertions.fail();
    }
    if(itr.hasNext()) {
      Assertions.fail();
    }
    }
    // this next test will test if the iterator with only the set max value will work
    {
      IterableRedBlackTree<Integer> IRBT = new IterableRedBlackTree<Integer>();
      IRBT.setIteratorMax(55);
      //should iterate through all values smaller than or EQUAL to 55
      IRBT.insert(50);
      IRBT.insert(30);
      IRBT.insert(70);
      IRBT.insert(10);
      IRBT.insert(40);
      IRBT.insert(60);
      IRBT.insert(20);
      IRBT.insert(55);
      IRBT.insert(65);
      
      Iterator<Integer> itr =IRBT.iterator();
      
      if(itr.hasNext()==false) {
        Assertions.fail();
      }
      if(itr.next()!=10) {
        Assertions.fail();
      }
      if(itr.next()!=20) {
        Assertions.fail();
      }
      if(itr.next()!=30) {
        Assertions.fail();
      }
      if(itr.next()!=40) {
        Assertions.fail();
      }
      if(itr.next()!=50) {
        Assertions.fail();
      }
      if(itr.next()!=55) {
        Assertions.fail();
      }
      //if it has any values after 55 fail
      if(itr.hasNext()) {
        Assertions.fail();
      }
      }
  }


  /**
   * The first test on this tree:
   * This will be a iterator with no starting point, using strings, has duplicates
   * The second test on the same tree
   * This will be a test with a starting point, using strings, and has duplicates
   */
  @Test
  public void IterableRedBlackTreeTest2() {
    {
    IterableRedBlackTree<String> IRBT2 = new IterableRedBlackTree<String>();
    IRBT2.insert("F");
    IRBT2.insert("D");
    IRBT2.insert("J");
    IRBT2.insert("B");
    IRBT2.insert("C");
    IRBT2.insert("C");
    IRBT2.insert("K");
    IRBT2.insert("Y");
    IRBT2.insert("T");
    IRBT2.insert("E");
    IRBT2.insert("F");
    IRBT2.insert("B");

    
      //min and max should both be null so this iterator should iterate through the entire tree
    Iterator<String> itr2 =IRBT2.iterator();
    if(!itr2.hasNext()) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("B")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("B")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("C")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("C")!=0) {
      Assertions.fail();
    }
    //should have two nodes each of B and C
    if(itr2.next().compareTo("D")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("E")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("F")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("F")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("J")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("K")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("T")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("Y")!=0) {
      Assertions.fail();
    }
    if(itr2.hasNext()) {
      Assertions.fail();
    }
    }
    
    //With a start point, This test should not include either C value or any before 
    {
    IterableRedBlackTree<String> IRBT2 = new IterableRedBlackTree<String>();
    IRBT2.setIteratorMin("C");
    IRBT2.insert("F");
    IRBT2.insert("D");
    IRBT2.insert("J");
    IRBT2.insert("B");
    IRBT2.insert("C");
    IRBT2.insert("C");
    IRBT2.insert("K");
    IRBT2.insert("Y");
    IRBT2.insert("T");
    IRBT2.insert("E");
    IRBT2.insert("F");
    IRBT2.insert("B");

    
    Iterator<String> itr2 =IRBT2.iterator();
    if(!itr2.hasNext()) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("C")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("C")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("D")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("E")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("F")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("F")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("J")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("K")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("T")!=0) {
      Assertions.fail();
    }
    if(itr2.next().compareTo("Y")!=0) {
      Assertions.fail();
    }
    if(itr2.hasNext()) {
      Assertions.fail();
    }
    }
  }

  /**
   * This test will have a tree with duplicates, integer values and both a stop and start point!!!!!
   */
  @Test
  public void IterableRedBlackTreeTest3() {
    
    {
      IterableRedBlackTree<Integer> IRBT = new IterableRedBlackTree<Integer>();
      IRBT.insert(50);
      IRBT.insert(30);
      IRBT.insert(70);
      IRBT.insert(10);
      IRBT.insert(40);
      IRBT.insert(60);
      IRBT.insert(20);
      IRBT.insert(55);
      IRBT.insert(65);
      IRBT.insert(100);
      IRBT.insert(5);
      IRBT.setIteratorMax(70);
      IRBT.setIteratorMin(20);


      Iterator<Integer> itr =IRBT.iterator();
      
      if(itr.hasNext()==false) {
        Assertions.fail();
      }
      
      if(itr.next()!=20) {
        Assertions.fail();
      }
      if(itr.next()!=30) {
        Assertions.fail();
      }
      if(itr.next()!=40) {
        Assertions.fail();
      }
      if(itr.next()!=50) {
        Assertions.fail();
      }
      if(itr.next()!=55) {
        Assertions.fail();
      }
      if(itr.next()!=60) {
        Assertions.fail();
      }
      if(itr.next()!=65) {
        Assertions.fail();
      }
      if(itr.next()!=70) {
        Assertions.fail();
      }
      if(itr.hasNext()) {
        Assertions.fail();
      }
      }
    //this test tests stop and start points that dont fall on a value in the tree
    {
      IterableRedBlackTree<Integer> IRBT = new IterableRedBlackTree<Integer>();
      IRBT.insert(50);
      IRBT.insert(30);
      IRBT.insert(70);
      IRBT.insert(10);
      IRBT.insert(40);
      IRBT.insert(60);
      IRBT.insert(20);
      IRBT.insert(55);
      IRBT.insert(65);
      IRBT.insert(100);
      IRBT.insert(5);
      IRBT.setIteratorMax(56);
      IRBT.setIteratorMin(11);


      Iterator<Integer> itr =IRBT.iterator();
      
      if(itr.hasNext()==false) {
        Assertions.fail();
      }
      
      if(itr.next()!=20) {
        Assertions.fail();
      }
      if(itr.next()!=30) {
        Assertions.fail();
      }
      if(itr.next()!=40) {
        Assertions.fail();
      }
      if(itr.next()!=50) {
        Assertions.fail();
      }
      if(itr.next()!=55) {
        Assertions.fail();
      }
      
      if(itr.hasNext()) {
        Assertions.fail();
      }
      }
    //this test should have a max and min that make it so the iterator has no values to go thru
    {
      IterableRedBlackTree<Integer> IRBT = new IterableRedBlackTree<Integer>();
      IRBT.insert(50);
      IRBT.insert(30);
      IRBT.insert(70);
      IRBT.insert(10);
      IRBT.insert(40);
      IRBT.insert(60);
      IRBT.insert(20);
      IRBT.insert(55);
      IRBT.insert(65);
      IRBT.insert(100);
      IRBT.insert(5);
      IRBT.setIteratorMax(56);
      IRBT.setIteratorMin(59);

      //there are no values between 56 and 59 so the iterator should have no next value
      Iterator<Integer> itr =IRBT.iterator();
      
      
      if(itr.hasNext()) {
        Assertions.fail();
      }
      }
    // this test has a min and a max and duplicate values 
    {
      IterableRedBlackTree<Integer> IRBT = new IterableRedBlackTree<Integer>();
      IRBT.insert(50);
      IRBT.insert(30);
      IRBT.insert(30);
      IRBT.insert(70);
      IRBT.insert(10);
      IRBT.insert(40);
      IRBT.insert(60);
      IRBT.insert(20);
      IRBT.insert(55);
      IRBT.insert(55);
      IRBT.insert(65);
      IRBT.insert(100);
      IRBT.insert(5);
      IRBT.insert(5);
      IRBT.insert(5);

      IRBT.setIteratorMax(55);
      IRBT.setIteratorMin(9);


      Iterator<Integer> itr =IRBT.iterator();
      
      if(itr.hasNext()==false) {
        Assertions.fail();
      }
      if(itr.next()!=10) {
        Assertions.fail();
      }
      if(itr.next()!=20) {
        Assertions.fail();
      }
      if(itr.next()!=30) {
        Assertions.fail();
      }
      if(itr.next()!=30) {
        Assertions.fail();
      }
      if(itr.next()!=40) {
        Assertions.fail();
      }
      if(itr.next()!=50) {
        Assertions.fail();
      }
      if(itr.next()!=55) {
        Assertions.fail();
      }
      if(itr.next()!=55) {
        Assertions.fail();
      }
      
      if(itr.hasNext()) {
        Assertions.fail();
      }
      }
  }


}
