
public class BSTRotation<T extends Comparable<T>> extends BinarySearchTree<T> {
  
  
  /**
   * Performs the rotation operation on the provided nodes within this tree. When the provided child
   * is a left child of the provided parent, this method will perform a right rotation. When the
   * provided child is a right child of the provided parent, this method will perform a left
   * rotation. When the provided nodes are not related in one of these ways, this method will either
   * throw a NullPointerException: when either reference is null, or otherwise will throw an
   * IllegalArgumentException.
   *
   * @param child  is the node being rotated from child to parent position
   * @param parent is the node being rotated from parent to child position
   * @throws NullPointerException     when either passed argument is null
   * @throws IllegalArgumentException when the provided child and parent nodes are not initially
   *                                  (pre-rotation) related that way
   */
  protected void rotate(BSTNode<T> child, BSTNode<T> parent)
      throws NullPointerException, IllegalArgumentException {
    if (child == null || parent == null) {
      throw new NullPointerException("child or parent can't be null");
    }
    if (child.getUp() != parent) {
      throw new IllegalArgumentException("the child and parent nodes are not correctly related");
    }
    // now we know neither node is null and the child and parent are relate correctly
    // check if we need to do a left or right rotation
    if (!child.isRightChild()) {
      // we do a right rotation
      if (parent.getUp() == null) {
        super.root = child;
        child.setUp(null);
        rotateHelperRight(child, parent);
        return;
      }
      // the parent is not the root of the tree
      else if (parent.isRightChild()) {
        super.root = root;

        parent.getUp().setRight(child);

        child.setUp(parent.getUp());

        rotateHelperRight(child, parent);
        return;
      }
      else {
        parent.getUp().setLeft(child);
        child.setUp(parent.getUp());
        rotateHelperRight(child, parent);
        return;
      }

    } else {
      // we do a left rotation because the child is to the right of the parent
      if (parent.getUp() == null) {
        rotateHelperLeft(child, parent);
        super.root = child;
        child.setUp(null);
        return;
      }
      else if (parent.isRightChild()) {
        parent.getUp().setRight(child);
        child.setUp(parent.getUp());
        rotateHelperLeft(child, parent);
        return;
      }
      else {
        parent.getUp().setLeft(child);
        child.setUp(parent.getUp());
        rotateHelperLeft(child, parent);
        return;
      }
    }
  }

  /**
   * private helper method for right rotations
   * 
   * @param child
   * @param parent
   */
  private void rotateHelperRight(BSTNode<T> child, BSTNode<T> parent) {
    
    parent.setLeft(child.getRight());

    child.setRight(parent);


    parent.setUp(child);

    if(parent.getLeft()!=null) {
    parent.getLeft().setUp(parent);
    }


  }

  /**
   * private helper method for left rotations
   * 
   * @param child
   * @param parent
   */
  private void rotateHelperLeft(BSTNode<T> child, BSTNode<T> parent) {
    parent.setRight(child.getLeft());

    child.setLeft(parent);

    parent.setUp(child);
    if(parent.getRight()!=null) {
    parent.getRight().setUp(parent);
    }

  }

  /**
   * At a minimum these tests should check for correct behavior under the following circumstances:
   * 
   * Performing both left and right rotations. Performing rotations that include the root node, and
   * some that do not. Performing rotations on parent-child pairs of nodes that have between them 0,
   * 1, 2, and 3 shared children (that do not include the child being rotated).
   * 
   *Test 1 performs a Right rotation that includes the root node
   * 
   * @return
   */
  public boolean test1() {
    
    //BinarySearchTree_Placeholder<String> test1 = new BinarySearchTree_Placeholder<String>();
    BSTRotation<String> bstRotationTest1 = new BSTRotation<String>();
    
    bstRotationTest1.insert("E");
    bstRotationTest1.insert("B");
    bstRotationTest1.insert("H");
    bstRotationTest1.insert("A");
    bstRotationTest1.insert("D");
    bstRotationTest1.insert("F");
    bstRotationTest1.insert("J");
    bstRotationTest1.insert("C");
    bstRotationTest1.insert("G");
    bstRotationTest1.insert("I");
    bstRotationTest1.insert("K");
   
    bstRotationTest1.rotate(bstRotationTest1.root.getLeft(), bstRotationTest1.root);
    if(bstRotationTest1.root.toLevelOrderString().compareTo("[ B, A, E, D, H, C, F, J, G, I, K ]")!=0) {
      return false;
    }
    if(bstRotationTest1.root.toInOrderString().compareTo("[ A, B, C, D, E, F, G, H, I, J, K ]")!=0) {
      return false;
    }
    if(bstRotationTest1.root.getUp()!=null) {
      return false;
    }
    return true;
  }

  /**
   * test 2 for BST Rotation
   * Performs a left rotation on the root node and its child
   * 
   * @return
   */
  public boolean test2() {
   // BinarySearchTree_Placeholder<String> test2 = new BinarySearchTree_Placeholder<String>();
    BSTRotation<String> bstRotationtest2 = new BSTRotation<String>();
    
    bstRotationtest2.insert("E");
    bstRotationtest2.insert("B");
    bstRotationtest2.insert("H");
    bstRotationtest2.insert("A");
    bstRotationtest2.insert("D");
    bstRotationtest2.insert("F");
    bstRotationtest2.insert("J");
    bstRotationtest2.insert("C");
    bstRotationtest2.insert("G");
    bstRotationtest2.insert("I");
    bstRotationtest2.insert("K");
    bstRotationtest2.rotate(bstRotationtest2.root.getRight(), bstRotationtest2.root);
   if(!bstRotationtest2.root.getData().equals("H")) {
     return false;
   }
    if(bstRotationtest2.root.toLevelOrderString().compareTo("[ H, E, J, B, F, I, K, A, D, G, C ]")!=0) {
      return false;}
    if(bstRotationtest2.root.toInOrderString().compareTo("[ A, B, C, D, E, F, G, H, I, J, K ]")!=0) {
      return false;}
   
    if(bstRotationtest2.root.getUp()!=null) {
      return false;
    }
    return true;
  }

  /**
   * test 3 for BST Rotation
   * Rotate D and C,, C being a leaf and D being the parent with only one child
   * Right rotation
   * 
   * @return
   */
  public boolean test3() {
    //BinarySearchTree_Placeholder<String> test3 = new BinarySearchTree_Placeholder<String>();
    BSTRotation<String> bstRotationTest3 = new BSTRotation<String>();
    bstRotationTest3.insert("E");
    bstRotationTest3.insert("B");
    bstRotationTest3.insert("H");
    bstRotationTest3.insert("A");
    bstRotationTest3.insert("D");
    bstRotationTest3.insert("F");
    bstRotationTest3.insert("J");
    bstRotationTest3.insert("C");
    bstRotationTest3.insert("G");
    bstRotationTest3.insert("I");
    bstRotationTest3.insert("K");

    bstRotationTest3.rotate(bstRotationTest3.root.getRight().getLeft().getRight(),bstRotationTest3.root.getRight().getLeft() );
    if(bstRotationTest3.root.toLevelOrderString().compareTo("[ E, B, H, A, D, G, J, C, F, I, K ]")!=0) {
      return false;}
    if(bstRotationTest3.root.toInOrderString().compareTo("[ A, B, C, D, E, F, G, H, I, J, K ]")!=0) {
      return false;}
    
    return true;
  }
  
  /**
   * test 4 for BST Rotation
   * Rotate F and G,, G being a leaf and F being the parent with only one child
   * Left rotation
   * 
   * @return
   */
  public boolean test4() {
    //BinarySearchTree_Placeholder<String> test4 = new BinarySearchTree_Placeholder<String>();
    BSTRotation<String> bstRotationtest4 = new BSTRotation<String>();
    bstRotationtest4.insert("E");
    bstRotationtest4.insert("B");
    bstRotationtest4.insert("H");
    bstRotationtest4.insert("A");
    bstRotationtest4.insert("D");
    bstRotationtest4.insert("F");
    bstRotationtest4.insert("J");
    bstRotationtest4.insert("C");
    bstRotationtest4.insert("G");
    bstRotationtest4.insert("I");
    bstRotationtest4.insert("K");
    bstRotationtest4.rotate(bstRotationtest4.root.getLeft().getRight().getLeft(), bstRotationtest4.root.getLeft().getRight());
    if(bstRotationtest4.root.toLevelOrderString().compareTo("[ E, B, H, A, C, F, J, D, G, I, K ]")!=0) {

      return false;}

    if(bstRotationtest4.root.toInOrderString().compareTo("[ A, B, C, D, E, F, G, H, I, J, K ]")!=0) {
      return false;}
    return true;
  }
/**
 * test 5 for BST rotation 
 * 
 * @return
 */
  public boolean test5() {
    //BinarySearchTree_Placeholder<String> test5 = new BinarySearchTree_Placeholder<String>();
    BSTRotation<String> bstRotationtest5 = new BSTRotation<String>();
    bstRotationtest5.insert("E");
    bstRotationtest5.insert("B");
    bstRotationtest5.insert("H");
    bstRotationtest5.insert("A");
    bstRotationtest5.insert("D");
    bstRotationtest5.insert("F");
    bstRotationtest5.insert("J");
    bstRotationtest5.insert("C");
    bstRotationtest5.insert("G");
    bstRotationtest5.insert("I");
    bstRotationtest5.insert("K");
    bstRotationtest5.rotate(bstRotationtest5.root.getRight().getLeft(), bstRotationtest5.root.getRight());

    if(bstRotationtest5.root.toLevelOrderString().compareTo("[ E, B, F, A, D, H, C, G, J, I, K ]")!=0) {

      return false;}
    if(bstRotationtest5.root.toInOrderString().compareTo("[ A, B, C, D, E, F, G, H, I, J, K ]")!=0) {
      return false;}
    
    
    return true;
  }
  /**
   * test 6 for BST rotation 
   * 0 shared nodes
   * 
   * @return
   */
  public boolean test6() {
    BSTRotation<String> bstRotationtest6 = new BSTRotation<String>();
    bstRotationtest6.insert("B");
    bstRotationtest6.insert("D");
    bstRotationtest6.rotate(bstRotationtest6.root.getRight(), bstRotationtest6.root);
    if(bstRotationtest6.root.toLevelOrderString().compareTo("[ D, B ]")!=0) {
      return false;}
    if(bstRotationtest6.root.toInOrderString().compareTo("[ B, D ]")!=0) {
      return false;}
    
    return true;
  }
  /**
   * test 7 for BST rotation 
   * 1 shared nodes
   * 
   * @return
   */
  public boolean test7() {
    BSTRotation<String> bstRotationtest7 = new BSTRotation<String>();
    bstRotationtest7.insert("B");
    bstRotationtest7.insert("D");
    bstRotationtest7.insert("E");

    bstRotationtest7.rotate(bstRotationtest7.root.getRight(), bstRotationtest7.root);
    if(bstRotationtest7.root.toLevelOrderString().compareTo("[ D, B, E ]")!=0) {
      return false;}
    if(bstRotationtest7.root.toInOrderString().compareTo("[ B, D, E ]")!=0) {
      return false;}

    return true;
  }
  /**
   * test 8 for BST rotation 
   * 2 shared nodes
   * 
   * @return
   */
  public boolean test8() {
    BSTRotation<String> bstRotationtest8 = new BSTRotation<String>();
    bstRotationtest8.insert("B");
    bstRotationtest8.insert("D");
    bstRotationtest8.insert("E");
    bstRotationtest8.insert("C");
    bstRotationtest8.rotate(bstRotationtest8.root.getRight(), bstRotationtest8.root);

    if(bstRotationtest8.root.toLevelOrderString().compareTo("[ D, B, E, C ]")!=0) {
      return false;}
    if(bstRotationtest8.root.toInOrderString().compareTo("[ B, C, D, E ]")!=0) {
      return false;}
    return true;
  }
  /**
   * test 9 for BST rotation 
   *  3 shared nodes
   * 
   * @return
   */
  public boolean test9() {
    BSTRotation<String> bstRotationtest9 = new BSTRotation<String>();
    bstRotationtest9.insert("B");
    bstRotationtest9.insert("D");
    bstRotationtest9.insert("E");
    bstRotationtest9.insert("C");
    bstRotationtest9.insert("A");

    bstRotationtest9.rotate(bstRotationtest9.root.getRight(), bstRotationtest9.root);
    if(bstRotationtest9.root.toLevelOrderString().compareTo("[ D, B, E, A, C ]")!=0) {
      return false;}
    if(bstRotationtest9.root.toInOrderString().compareTo("[ A, B, C, D, E ]")!=0) {
      return false;}
    return true;
  }



  /**
   * main method for testing purposes
   * 
   * @param args
   */
  public static void main(String args[]) {
    BSTRotation<String> bstRotation = new BSTRotation<String>();
    BSTRotation<String> bstRotation2 = new BSTRotation<String>();
    BSTRotation<String> bstRotation3 = new BSTRotation<String>();
    BSTRotation<String> bstRotation4 = new BSTRotation<String>();
    BSTRotation<String> bstRotation5 = new BSTRotation<String>();
    BSTRotation<String> bstRotation6 = new BSTRotation<String>();
    BSTRotation<String> bstRotation7 = new BSTRotation<String>();
    BSTRotation<String> bstRotation8 = new BSTRotation<String>();
    BSTRotation<String> bstRotation9 = new BSTRotation<String>();

    boolean test1 = bstRotation.test1();
    System.out.println("test1(): " + (test1 ? "pass" : "FAIL"));
    boolean test2 = bstRotation2.test2();
    System.out.println("test2(): " + (test2 ? "pass" : "FAIL"));
    boolean test3 = bstRotation3.test3();
    System.out.println("test3(): " + (test3 ? "pass" : "FAIL"));
    boolean test4 = bstRotation4.test4();
    System.out.println("test4(): " + (test4 ? "pass" : "FAIL"));
    boolean test5 = bstRotation5.test5();
    System.out.println("test5(): " + (test5 ? "pass" : "FAIL"));
    boolean test6 = bstRotation6.test6();
    System.out.println("test6(): " + (test6 ? "pass" : "FAIL"));
    boolean test7 = bstRotation7.test7();
    System.out.println("test7(): " + (test7 ? "pass" : "FAIL"));
    boolean test8 = bstRotation8.test8();
    System.out.println("test8(): " + (test8 ? "pass" : "FAIL"));
    boolean test9 = bstRotation9.test9();
    System.out.println("test9(): " + (test9 ? "pass" : "FAIL"));

  }
}
