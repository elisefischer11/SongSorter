import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
public class RedBlackTree<T extends Comparable<T>> extends BSTRotation<T> {

  // protected RBTNode<T> root;
/**
 * over rides insert from BinarySearchTree.java
 * 
 * uses BinarySearchTrees insertHelper method to insert node of new value into tree
 * 
 * ensures tat any node insertd into the tree is a rednose of type RBTNode
 * 
 * ensures that ensureRedProperty is called for every newly inserted redNode 
 * With the exception of the root node to identify and repair a potiential red property violation
 * 
 * sets the color of the root node to black after the insertion of a new red node and any potiential red property reapir operations to ensure a black root node
 * To set color of root node cast the root node type to RBTNode 
 * 
 * 
 * @param data
 */
  @Override
  public void insert(T data) {
    RBTNode<T> newNode = new RBTNode<T>(data);
    //every ewNode inserted should be red
    newNode.isRed=true;
    
    if(this.root==null) {
      //if the tree is empty make this newNode the root
      this.root=newNode;
      //set the root node to be black 
      ((RBTNode<T>)this.root).isRed=false;
    }
    else {
    //sets the color of the root node to black after the insertion of a new red node and any potential 
      //red property repair operations to ensure a black root node. 
    insertHelper(newNode,this.root);
    ((RBTNode<T>)this.root).isRed=false;
    ensureRedProperty(newNode);
    ((RBTNode<T>)this.root).isRed=false;

    }
      }

  /**
   * Checks if a new red node in the RedBlackTree causes a red property violation by having a red
   * parent. If this is not the case, the method terminates without making any changes to the tree.
   * If a red property violation is detected, then the method repairs this violation and any
   * additional red property violations that are generated as a result of the applied repair
   * operation.
   * 
   * @param newRedNode a newly inserted red node, or a node turned red by previous repair
   */
  protected void ensureRedProperty(RBTNode<T> newRedNode) {
    if(!newRedNode.getUp().isRed) {
      //if the newly inserted red node's parent is black this method does nothing and returns
      return;
      
    }
    //otherwise there is a violation that needs to be fixed !!
    RBTNode<T> aunt=null;
    //look at aunt
    if(newRedNode.getUp().isRightChild()) {
     aunt = newRedNode.getUp().getUp().getLeft();
    }
    else {
      aunt = newRedNode.getUp().getUp().getRight();

    }
    RBTNode<T> origParent= newRedNode.getUp();
    RBTNode<T> origGrandparent= newRedNode.getUp().getUp();
    //if black or null: rotate -> rotate & color swap 
    
    if(aunt==null ||!aunt.isRed) {
      //first rotation: if relation between partent and grapndparent is different than parent and insert 
        //rotate parent and insert
      Boolean firstRotate;
      if((newRedNode.isRightChild()&&origParent.isRightChild())||(!newRedNode.isRightChild()&&!origParent.isRightChild())) {
        firstRotate =false;
      }
      else {
        firstRotate= true;
      }
      if(firstRotate) {
        rotate(newRedNode,newRedNode.getUp());
        //second rotation: rotate grandparent and parent(could be insert now if first rotation)
        //this should rotate the insert and its parent( previously grandparent but shoud be parent reference now because of prior roatation
        rotate(newRedNode,newRedNode.getUp());
        //color swap new root and node pushed over 
        origGrandparent.isRed=true;
        newRedNode.isRed=false;
      }
      else {
        rotate(newRedNode.getUp(),newRedNode.getUp().getUp());
        //color swap new root and node pushed over 
         origParent.isRed=false;
         origGrandparent.isRed=true;
        
      }
      
      //dont need to check above for violations so return the method
      return;
    }
    
  //if aunt is red: recolor 
    if(aunt.isRed) {
      newRedNode.getUp().getUp().isRed=true;
      newRedNode.getUp().isRed=false;
      aunt.isRed=false;
      //new red node is grandparent 
      //so call ensureRedproperty with granparent?
      ((RBTNode<T>)this.root).isRed=false;
      //if the grandparent is the root dont call recursivally 
      if(!newRedNode.getUp().getUp().isRed()) {return;}
      ensureRedProperty(newRedNode.getUp().getUp());
    }
    
   
    
    
  
  }

  
  /**
   * This test uses question 2 from quiz three
   * This tests insertion with a Red aunt no recursion 
   */
  @Test
  public void tester1() {
    RedBlackTree<String> test1BST = new RedBlackTree<String>();
    test1BST.insert("K");
    //tests inserting root node -should be black
    if(((RBTNode<String>)test1BST.root).isRed) {Assertions.fail();}
    test1BST.insert("G");
    test1BST.insert("V");
    //these should both be red nodes with no violations 
    if(!(((RBTNode<String>)test1BST.root).getLeft().isRed)) {
      Assertions.fail();
    }
    if(!(((RBTNode<String>)test1BST.root).getRight().isRed)) {
      Assertions.fail();
    }
    test1BST.insert("R");
    //this will be a reolor operation that turns the root red but should be black
    if(((RBTNode<String>)test1BST.root).isRed) {Assertions.fail();}
    //both aunt and parent will bechanged to black 
    if((((RBTNode<String>)test1BST.root).getLeft().isRed)) { Assertions.fail(); }
    if((((RBTNode<String>)test1BST.root).getRight().isRed)) {Assertions.fail();}
    //inserted node should still be red
    if(!(((RBTNode<String>)test1BST.root).getRight().getLeft().isRed)) {Assertions.fail();}
    
    // this tests an insert that will not require any repair operations
    test1BST.insert("X");
    if(((RBTNode<String>)test1BST.root).isRed) {Assertions.fail();}
    if((((RBTNode<String>)test1BST.root).getLeft().isRed)) { Assertions.fail(); }
    if((((RBTNode<String>)test1BST.root).getRight().isRed)) {Assertions.fail();}
    if(!(((RBTNode<String>)test1BST.root).getRight().getLeft().isRed)) {Assertions.fail();}
    //new node X should still be red
    if(!(((RBTNode<String>)test1BST.root).getRight().getRight().isRed)) {Assertions.fail();}

    test1BST.insert("B");
    test1BST.insert("I");
    //also will not require repair operations
    if(((RBTNode<String>)test1BST.root).isRed) {Assertions.fail();}
    if((((RBTNode<String>)test1BST.root).getLeft().isRed)) { Assertions.fail(); }
    if((((RBTNode<String>)test1BST.root).getRight().isRed)) {Assertions.fail();}
    if(!(((RBTNode<String>)test1BST.root).getRight().getLeft().isRed)) {Assertions.fail();}
    if(!(((RBTNode<String>)test1BST.root).getRight().getRight().isRed)) {Assertions.fail();}
    //new nodes B and I should both be red!!
    if(!(((RBTNode<String>)test1BST.root).getLeft().getLeft().isRed)) {Assertions.fail();}
    if(!(((RBTNode<String>)test1BST.root).getLeft().getRight().isRed)) {Assertions.fail();}
    //GReat!!!
    //next inserting E - has red aunt =recolor 
    test1BST.insert("E");
    if(((RBTNode<String>)test1BST.root).isRed) {Assertions.fail();}
    //g should turn red 
    if(!(((RBTNode<String>)test1BST.root).getLeft().isRed)) { Assertions.fail(); }
    if((((RBTNode<String>)test1BST.root).getRight().isRed)) {Assertions.fail();}
    if(!(((RBTNode<String>)test1BST.root).getRight().getLeft().isRed)) {Assertions.fail();}
    if(!(((RBTNode<String>)test1BST.root).getRight().getRight().isRed)) {Assertions.fail();}
    //bi and I should turn black
    if((((RBTNode<String>)test1BST.root).getLeft().getLeft().isRed)) {Assertions.fail();}
    if((((RBTNode<String>)test1BST.root).getLeft().getRight().isRed)) {Assertions.fail();}
    //new E should be red
    if(!(((RBTNode<String>)test1BST.root).getLeft().getLeft().getRight().isRed)) {Assertions.fail();}
    test1BST.insert("A");
    //should be red
    if(!(((RBTNode<String>)test1BST.root).getLeft().getLeft().getLeft().isRed)) {Assertions.fail();}
    test1BST.insert("Q");
    if(((RBTNode<String>)test1BST.root).isRed) {Assertions.fail();}
    if(!((RBTNode<String>)test1BST.root).getRight().isRed) {Assertions.fail();}
    if(((RBTNode<String>)test1BST.root).getRight().getRight().isRed) {Assertions.fail();}
    if(((RBTNode<String>)test1BST.root).getRight().getLeft().isRed) {Assertions.fail();}
    if(!((RBTNode<String>)test1BST.root).getRight().getLeft().getLeft().isRed) {Assertions.fail();}


  }
  /**
   * This test tests the insertion of a node that violates the redblacktree requirements and has a black aunt
   * 
   */
  @Test
  public void tester2() {
    {
    RedBlackTree<String> test2BST = new RedBlackTree<String>();
    test2BST.insert("K");
    test2BST.insert("V");
    test2BST.insert("X");
    //aunt is null
    //no first rotate
    //root should be black and V
    if(((RBTNode<String>)test2BST.root).isRed) {Assertions.fail();}
    if(!((RBTNode<String>)test2BST.root).getData().equals("V")) {Assertions.fail();}
    //right of root shou;d be red and x 
    if(!((RBTNode<String>)test2BST.root).getRight().isRed) {Assertions.fail();}
    if(!((RBTNode<String>)test2BST.root).getRight().getData().equals("X")) {Assertions.fail();}
    //left of root should be K and red 
    if(!((RBTNode<String>)test2BST.root).getLeft().isRed) {Assertions.fail();}
    if(!((RBTNode<String>)test2BST.root).getLeft().getData().equals("K")) {Assertions.fail();}
    }
    //now a test with a black aunt that WILL require the first rotation
    {
      RedBlackTree<String> test2BST = new RedBlackTree<String>();
      test2BST.insert("K");
      test2BST.insert("V");
      test2BST.insert("S");
      //aunt is null
      //no first rotate
      //root should be black and S
      if(((RBTNode<String>)test2BST.root).isRed) {Assertions.fail();}
      if(!((RBTNode<String>)test2BST.root).getData().equals("S")) {Assertions.fail();}
      //right of root shou;d be red and V
      if(!((RBTNode<String>)test2BST.root).getRight().isRed) {Assertions.fail();}
      if(!((RBTNode<String>)test2BST.root).getRight().getData().equals("V")) {Assertions.fail();}
      //left of root should be K and red 
      if(!((RBTNode<String>)test2BST.root).getLeft().isRed) {Assertions.fail();}
      if(!((RBTNode<String>)test2BST.root).getLeft().getData().equals("K")) {Assertions.fail();}
    }
   
  }
   
  /**
   * This tests recursive repair ability, black aunt 1st and second rotations, black aunt one rotation
   * inserting root,
   * This is example we went over in class
   * 
   */
  @Test
  public void tester3() {
    RedBlackTree<Integer> test3BST = new RedBlackTree<Integer>();
    test3BST.insert(7);
    test3BST.insert(14);
    test3BST.insert(18);
    test3BST.insert(23);
    test3BST.insert(1);
    test3BST.insert(11);
    test3BST.insert(20);
    test3BST.insert(29);
    test3BST.insert(25);
    test3BST.insert(27);
    if(((RBTNode<Integer>)test3BST.root).isRed) {Assertions.fail();}
    if(((RBTNode<Integer>)test3BST.root).getData()!=20) {Assertions.fail();}
    if(!((RBTNode<Integer>)test3BST.root).getRight().isRed) {Assertions.fail();}
    if(((RBTNode<Integer>)test3BST.root).getRight().getData()!=25) {Assertions.fail();}
    
    if(!((RBTNode<Integer>)test3BST.root).getLeft().isRed) {Assertions.fail();}
    if(((RBTNode<Integer>)test3BST.root).getLeft().getData()!=14) {Assertions.fail();}
    
    if(((RBTNode<Integer>)test3BST.root).getLeft().getLeft().isRed) {Assertions.fail();}
    if(((RBTNode<Integer>)test3BST.root).getLeft().getLeft().getData()!=7) {Assertions.fail();}
    
    if(((RBTNode<Integer>)test3BST.root).getLeft().getRight().isRed) {Assertions.fail();}
    if(((RBTNode<Integer>)test3BST.root).getLeft().getRight().getData()!=18) {Assertions.fail();}
    
    if(((RBTNode<Integer>)test3BST.root).getRight().getLeft().isRed) {Assertions.fail();}
    if(((RBTNode<Integer>)test3BST.root).getRight().getLeft().getData()!=23) {Assertions.fail();}
    
    if(((RBTNode<Integer>)test3BST.root).getRight().getRight().isRed) {Assertions.fail();}
    if(((RBTNode<Integer>)test3BST.root).getRight().getRight().getData()!=29) {Assertions.fail();}
    
    if(!((RBTNode<Integer>)test3BST.root).getLeft().getLeft().getLeft().isRed) {Assertions.fail();}
    if(((RBTNode<Integer>)test3BST.root).getLeft().getLeft().getLeft().getData()!=1) {Assertions.fail();}
    
    if(!((RBTNode<Integer>)test3BST.root).getLeft().getLeft().getRight().isRed) {Assertions.fail();}
    if(((RBTNode<Integer>)test3BST.root).getLeft().getLeft().getRight().getData()!=11) {Assertions.fail();}

    if(!((RBTNode<Integer>)test3BST.root).getRight().getRight().getLeft().isRed) {Assertions.fail();}
    if(((RBTNode<Integer>)test3BST.root).getRight().getRight().getLeft().getData()!=27) {Assertions.fail();}





  }
  
  
}
