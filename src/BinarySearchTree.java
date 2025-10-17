/**
 * This class is a BST that contains comparable data types
 * 
 */
public class BinarySearchTree<T extends Comparable<T>> implements SortedCollection<T> {
  //// include a protected field named root and with type
  // BSTNode that references the root node within your tree.
  protected BSTNode<T> root;

  @Override
  public void insert(T data) throws NullPointerException {
    if (data == null) {
      throw new NullPointerException("The data is null");
    }
    // create a new node with data that needs to be inserted
    BSTNode<T> newNode = new BSTNode<T>(data);

    // if the tree is empty the newNode will become the new root and the method
    // should return and not call the insertHelper method
    if (root == null) {
      root = newNode;
      return;
    }

    // Find the place in the BST where the data should be and insert the node there
    insertHelper(newNode, root);
  }

  /**
   * Performs the naive binary search tree insert algorithm to recursively insert the provided
   * newNode (which has already been initialized with a data value) into the provided tree/subtree.
   * When the provided subtree is null, this method does nothing.
   */
  protected void insertHelper(BSTNode<T> newNode, BSTNode<T> subtree) {
    // if provided subtree is null this method does nothing
    if (subtree == null) {
      return;
    }
    // compare what you are trying to insert with the node you are currently on
    int compare = subtree.getData().compareTo(newNode.getData());

    // if the node you are on is greater to or equal to the node you are trying to insert go left
    if (compare >= 0) {
      if (subtree.getLeft() == null) {
        subtree.setLeft(newNode);
        newNode.setUp(subtree);

        return;
      }
      insertHelper(newNode, subtree.getLeft());
    }
    // else

    if (compare < 0) {
      if (subtree.getRight() == null) {
        subtree.setRight(newNode);
        newNode.setUp(subtree);
        return;
      }
      insertHelper(newNode, subtree.getRight());
    }

  }

  /**
   * Check whether data is stored in the tree.
   * 
   * @param data the value to check for in the collection
   * @return true if the collection contains data one or more times, and false otherwise
   */
  @Override
  public boolean contains(Comparable<T> data) {
    BSTNode<T> dataNode = new BSTNode<T>((T) data);
    //if the root is null the tree contains nothing
    if (root == null) {
      return false;
    }
    if (containsHelper(root, dataNode) == null) {
      return false;
    }
    //if the containsHelper returns the found BSTNode contains returns tree
    return true;
  }

  /**
   * Helper Method for Contains
   */
  private BSTNode<T> containsHelper(BSTNode<T> subtree, BSTNode<T> dataNode) {
    if (subtree == null) {
      return null;
    }
    int compare = subtree.getData().compareTo(dataNode.getData());
    // base case is we fond a match, return the match
    if (compare == 0) {
      return dataNode;
    }

    // other base case is it is a leaf node and the target was not found
    if (subtree.getLeft() == null && subtree.getRight() == null) {
      return null;
    }
    // else go left or right depending on the compare value and continue searching
    if (compare > 0) {
      return containsHelper(subtree.getLeft(), dataNode);
    }
    if (compare < 0) {
      return containsHelper(subtree.getRight(), dataNode);
    }

    return null;

  }

  /**
   * Counts the number of values in the collection, with each duplicate value being counted
   * separately within the value returned.
   * 
   * @return the number of values in the collection, including duplicates
   */
  @Override
  public int size() {
    return sizeHelper(root);
  }

  /**
   * Helper Method for size
   */
  private int sizeHelper(BSTNode<T> root) {
    // base case if root is null
    if (root == null) {
      return 0;
    }
    // if not we could count the node (+1) and get the size of its left nd right subtrees
    return 1 + sizeHelper(root.getLeft()) + sizeHelper(root.getRight());

  }

  /**
   * Checks if the collection is empty.
   * 
   * @return true if the collection contains 0 values, false otherwise
   */
  @Override
  public boolean isEmpty() {
    //the tree is empty if the root is null
    if (root == null) {
      return true;
    }
    return false;
  }

  /**
   * Removes all values and duplicates from the collection.
   */
  @Override
  public void clear() {
    //setting the root to null clears the entire tree 
    root = null;
  }

  // TESTING
  /*
   * 1.Inserting multiple values as both left and right children in different orders to create
   * differently shaped trees. 2.Finding values that are both left and right leaves as well as
   * values stored in the interior of a tree (including at the root position). 3.Ensuring that the
   * size and clear methods are working through the building and clearing of a few different trees
   * worth of data. 4.Each test should make use of differently shaped trees, and across your tests
   * there should be at least one that holds Integers and one that holds Strings.
   */
  public boolean test1() {
    BinarySearchTree<Integer> testTree = new BinarySearchTree<Integer>();
    try {
      testTree.insert(null);
    } catch (NullPointerException e) {
      return true;
    }
    //ensure you cant insert a invalid value into the tree


    return false;
  }

  /*
   * test 2 for BinarySearchTree class
   */
  public boolean test2() {
    BinarySearchTree<Integer> testTree2 = new BinarySearchTree<Integer>();
    if (!testTree2.isEmpty()) {
      return false;
    }
    testTree2.insert(4);
    if (testTree2.isEmpty()) {
      return false;
    }
    if (testTree2.size() != 1) {
      return false;
    }
    testTree2.insert(5);
    if (testTree2.size() != 2) {
      return false;
    }
    testTree2.insert(7);
    if (testTree2.size() != 3) {
      return false;
    }
    testTree2.insert(6);
    if (testTree2.size() != 4) {
      return false;
    }
    testTree2.insert(3);
    if (testTree2.size() != 5) {
      return false;
    }

    if (testTree2.root.toLevelOrderString().compareTo("[ 4, 3, 5, 7, 6 ]") != 0) {
      return false;
    }
    if (testTree2.root.toInOrderString().compareTo("[ 3, 4, 5, 6, 7 ]") != 0) {
      return false;
    }
    if (!testTree2.contains(6)) {
      return false;
    }
    if (!testTree2.contains(4)) {
      return false;
    }
    if (!testTree2.contains(3)) {
      return false;
    }
    if (!testTree2.contains(5)) {
      return false;
    }
    if (!testTree2.contains(7)) {
      return false;
    }
    testTree2.clear();
    if (!testTree2.isEmpty()) {
      return false;
    }
    if (testTree2.size() != 0) {
      return false;
    }
    return true;
  }

  /*
   * test 2 for BinarySearchTree class
   */
  public boolean test3() {
    BinarySearchTree<Integer> testTree3 = new BinarySearchTree<Integer>();


    testTree3.insert(4);
    if (testTree3.isEmpty()) {
      return false;
    }
    if (testTree3.contains(7)) {
      return false;
    }
    if (!testTree3.contains(4)) {
      return false;
    }
    testTree3.clear();
    if (!testTree3.isEmpty()) {
      return false;

    }
    return true;
  }

  /*
   * test 4 for BinarySearchTree class
   */
  public boolean test4() {
    BinarySearchTree<String> testTree4 = new BinarySearchTree<String>();
    // string tests
    testTree4.insert("d");
    testTree4.insert("a");
    testTree4.insert("x");
    testTree4.insert("b");
    testTree4.insert("s");
    //five things have been inserted
    if (testTree4.size() != 5) {
      return false;
    }
    if (testTree4.root.toInOrderString().compareTo("[ a, b, d, s, x ]") != 0) {
      return false;
    }
    if (testTree4.root.toLevelOrderString().compareTo("[ d, a, x, b, s ]") != 0) {
      return false;
    }
    // test duplicates
    testTree4.insert("a");
    if (testTree4.root.toLevelOrderString().compareTo("[ d, a, x, a, b, s ]") != 0) {
      return false;
    }
    if (testTree4.size() != 6) {
      return false;
    }
    if (!testTree4.contains("a")) {
      return false;
    }
    if (!testTree4.contains("x")) {
      return false;
    }
    if (!testTree4.contains("b")) {
      return false;
    }
    if (!testTree4.contains("d")) {
      return false;
    }
    if (!testTree4.contains("s")) {
      return false;
    }
    return true;
  }

  /*
   * main method for BinarySearchTree Class runs tests
   */
  public static void main(String args[]) {
    BinarySearchTree<Integer> testTree = new BinarySearchTree<Integer>();
    BinarySearchTree<Integer> testTree2 = new BinarySearchTree<Integer>();
    BinarySearchTree<Integer> testTree3 = new BinarySearchTree<Integer>();
    BinarySearchTree<Integer> testTree4 = new BinarySearchTree<Integer>();

    boolean test1 = testTree.test1();
    System.out.println("test1(): " + (test1 ? "pass" : "FAIL"));
    boolean test2 = testTree2.test2();
    System.out.println("test2(): " + (test2 ? "pass" : "FAIL"));
    boolean test3 = testTree3.test3();
    System.out.println("test3(): " + (test3 ? "pass" : "FAIL"));
    boolean test4 = testTree4.test4();
    System.out.println("test4(): " + (test4 ? "pass" : "FAIL"));
  }

}
