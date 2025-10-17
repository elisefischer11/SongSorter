import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import org.junit.jupiter.api.Assertions;

public class BackendTests {
  @Test
  public void roleTest1() {
    // tests readData method
    Tree_Placeholder tree1 = new Tree_Placeholder();
    Backend be1 = new Backend(tree1);
    try {
      be1.readData("songs.csv");
      // List<String> returnList =be1.getRange(null, null);
      // for (int i =0; i<returnList.size();++i) {
      // System.out.println(returnList.get(i));
      // }

    } catch (IOException e) {
      // there should not be an IO expception when trying to read this file!!
      Assertions.fail();
    }

  }

  @Test
  public void roleTest2() {
    // test if the high and low parameters of the range are null a list of all three
    // song titles ranked by dancability should be returned
    {
      Tree_Placeholder tree2 = new Tree_Placeholder();
      Backend be = new Backend(tree2);
      List<String> returnList = be.getRange(null, null);
      if (returnList.size() != 3) {
        Assertions.fail();
      }
      if (!returnList.get(0).equals("A L I E N S")) {
        Assertions.fail();
      }
      if (!returnList.get(1).equals("Cake By The Ocean")) {
        Assertions.fail();
      }
      if (!returnList.get(2).equals("BO$$")) {
        Assertions.fail();
      }



    }
    {
      Tree_Placeholder tree2 = new Tree_Placeholder();
      Backend be = new Backend(tree2);
      List<String> returnList = be.getRange(40, 50);
      if (returnList.size() != 1) {
        Assertions.fail();
      }
      if (!returnList.get(0).equals("A L I E N S")) {
        Assertions.fail();
      }

      // for(String song:returnList) {
      // System.out.println(song);
      // }

    }
    // test tight range
    {
      Tree_Placeholder tree2 = new Tree_Placeholder();
      Backend be = new Backend(tree2);
      List<String> returnList = be.getRange(81, 81);
      if (returnList.size() != 1) {
        Assertions.fail();
      }
      if (!returnList.get(0).equals("BO$$")) {
        Assertions.fail();
      }

      // for(String song:returnList) {
      // System.out.println(song);
      // }

    }
    // test bounds that should return an empty list
    {
      Tree_Placeholder tree2 = new Tree_Placeholder();
      Backend be = new Backend(tree2);
      List<String> returnList = be.getRange(20, 30);
      if (returnList.size() != 0) {
        Assertions.fail();
      }
      if (!returnList.isEmpty()) {
        Assertions.fail();
      }

      // for(String song:returnList) {
      // System.out.println(song);
      // }

    }
    {
      Tree_Placeholder tree2 = new Tree_Placeholder();
      Backend be = new Backend(tree2);
      List<String> returnList = be.getRange(60, 90);
      // should include two songs
      if (returnList.size() != 2) {
        Assertions.fail();
      }
      if (!returnList.get(0).equals("Cake By The Ocean")) {
        Assertions.fail();
      }
      if (!returnList.get(1).equals("BO$$")) {
        Assertions.fail();
      }
      // now apply filter and see if hey stack properally

      returnList = be.setFilter(105);
      // should only be list with bpm smaller than 105 and dancability between 60 and 90
      // so should just be Bo$$
      if (returnList.size() != 1) {
        Assertions.fail();
      }
      if (!returnList.get(0).equals("BO$$")) {
        Assertions.fail();
      }
      // reset to null
      returnList = be.setFilter(null);
      // should return to list with only two songs in the last called get range so from 60 to 90
      if (returnList.size() != 2) {
        System.out.println(returnList.size());
        Assertions.fail();
      }
      if (!returnList.get(0).equals("Cake By The Ocean")) {
        Assertions.fail();
      }
      if (!returnList.get(1).equals("BO$$")) {
        Assertions.fail();
      }

      // now that the list is back to two items try to return the fiveMost

      returnList = be.fiveMost();
      if (returnList.size() != 2) {
        System.out.println(returnList.size());
        Assertions.fail();
      }
      if (!returnList.get(0).equals("Cake By The Ocean")) {
        Assertions.fail();
      }
      if (!returnList.get(1).equals("BO$$")) {
        Assertions.fail();
      }
    }

  }

  /**
   * Tests below tests the set filter
   */
  @Test
  public void roleTest3() {
    // only one song left after filter
    {
      Tree_Placeholder tree2 = new Tree_Placeholder();
      Backend be = new Backend(tree2);

      List<String> returnList = be.getRange(null, null);

      returnList = be.setFilter(104);
      if (returnList.size() != 1) {
        Assertions.fail();
      }
      if (!returnList.get(0).equals("BO$$")) {
        Assertions.fail();
      }
    }
    // no songs left after filter
    {
      Tree_Placeholder tree2 = new Tree_Placeholder();
      Backend be = new Backend(tree2);

      List<String> returnList = be.getRange(null, null);

      returnList = be.setFilter(100);
      if (returnList.size() != 0) {
        Assertions.fail();
      }


    }
    // all songs left after filter
    {
      Tree_Placeholder tree2 = new Tree_Placeholder();
      Backend be = new Backend(tree2);

      List<String> returnList = be.getRange(null, null);

      returnList = be.setFilter(200);
      if (returnList.size() != 3) {
        Assertions.fail();
      }
      // should be full list organized inorder of dancibility !!!
      if (!returnList.get(0).equals("A L I E N S")) {
        Assertions.fail();
      }
      if (!returnList.get(1).equals("Cake By The Ocean")) {
        Assertions.fail();
      }
      if (!returnList.get(2).equals("BO$$")) {
        Assertions.fail();
      }
      // now with all songs left return the fiveMost (should still be all the songs
      // in order of date (most recent first


      returnList = be.fiveMost();
      if (returnList.size() != 3) {
        Assertions.fail();
      }
      if (!returnList.get(0).equals("A L I E N S")) {
        Assertions.fail();
      }
      if (!returnList.get(1).equals("Cake By The Ocean")) {
        Assertions.fail();
      }
      if (!returnList.get(2).equals("BO$$")) {
        Assertions.fail();
      }
    }
  }

  /**
   * Tests below tests the set filter with user input f and 5. should only return songs 
   * aa bb cc dd because they are all under 5
   * 
   * Note: because of spacing issues I had to use separate contains statements for each line
   */
  @Test
  public void integrationRoleTest1() {
    IterableRedBlackTree<Song> tree1 = new IterableRedBlackTree<Song>();
    Song song1 = new Song("aa", "aa", "aa", 1, 1, 1, 1, 1, 1);
    Song song2 = new Song("bb", "bb", "b", 2, 2, 2, 2, 2, 2);
    Song song3 = new Song("cc", "cc", "cc", 3, 3, 3, 3, 3, 3);
    Song song4 = new Song("dd", "dd", "dd", 4, 4, 4, 4, 4, 4);
    Song song5 = new Song("ee", "ee", "ee", 5, 5, 5, 5, 5, 5);
    Song song6 = new Song("ff", "ff", "ff", 6, 6, 6, 6, 6, 6);
    Song song7 = new Song("gg", "gg", "gg", 7, 7, 7, 7, 7, 7);
    Song song8 = new Song("hh", "hh", "hh", 8, 8, 8, 8, 8, 8);


    tree1.insert(song6);
    tree1.insert(song8);
    tree1.insert(song1);
    tree1.insert(song5);
    tree1.insert(song7);
    tree1.insert(song2);
    tree1.insert(song4);
    tree1.insert(song3);
    
    Backend be = new Backend(tree1);
    String input = "f\n5\nq\n"; // Simulating command input
    TextUITester tester = new TextUITester(input);

    Frontend frontend = new Frontend(new Scanner(System.in), be);

    frontend.runCommandLoop();

    String output = tester.checkOutput();
    if (output.contains("Enter the filter threshold to filter songs (or press enter to clear the filter): Filtered songs by Speed:") && output.contains("aa") && output.contains("bb")&&output.contains("cc") &&output.contains("dd")) {
    } else {
      Assertions.fail(output);

    }


  }

  /**
   * Tests below tests the user input g which calls get songs and then asks for max and min values
   * this test tests with the values 5 nd 7 so songs ee,ff,gg should be returned
   */
  @Test
  public void integrationRoleTest2() {
    IterableRedBlackTree<Song> tree1 = new IterableRedBlackTree<Song>();
    Song song1 = new Song("aa", "aa", "aa", 1, 1, 1, 1, 1, 1);
    Song song2 = new Song("bb", "bb", "b", 2, 2, 2, 2, 2, 2);
    Song song3 = new Song("cc", "cc", "cc", 3, 3, 3, 3, 3, 3);
    Song song4 = new Song("dd", "dd", "dd", 4, 4, 4, 4, 4, 4);
    Song song5 = new Song("ee", "ee", "ee", 5, 5, 5, 5, 5, 5);
    Song song6 = new Song("ff", "ff", "ff", 6, 6, 6, 6, 6, 6);
    Song song7 = new Song("gg", "gg", "gg", 7, 7, 7, 7, 7, 7);
    Song song8 = new Song("hh", "hh", "hh", 8, 8, 8, 8, 8, 8);


    tree1.insert(song6);
    tree1.insert(song8);
    tree1.insert(song1);
    tree1.insert(song5);
    tree1.insert(song7);
    tree1.insert(song2);
    tree1.insert(song4);
    tree1.insert(song3);
    
    Backend be = new Backend(tree1);
    String input = "g\n5\n7\nq\n"; // Simulating command input
    TextUITester tester = new TextUITester(input);

    Frontend frontend = new Frontend(new Scanner(System.in), be);

    frontend.runCommandLoop();

    String output = tester.checkOutput();
    if (output.contains("Songs in the Danceability range:")&& output.contains("ee") && output.contains("ff")&& output.contains("gg")) {
    } else {
      Assertions.fail(output);

    }



  }

  /**
   * Tests below test the call to displayTopFive which calls fiveMost in backend
   */
  @Test
  public void integrationRoleTest3() {

    IterableRedBlackTree<Song> tree1 = new IterableRedBlackTree<Song>();
    Song song1 = new Song("aa", "aa", "aa", 1, 1, 1, 1, 1, 1);
    Song song2 = new Song("bb", "bb", "b", 2, 2, 2, 2, 2, 2);
    Song song3 = new Song("cc", "cc", "cc", 3, 3, 3, 3, 3, 3);
    Song song4 = new Song("dd", "dd", "dd", 4, 4, 4, 4, 4, 4);
    Song song5 = new Song("ee", "ee", "ee", 5, 5, 5, 5, 5, 5);
    Song song6 = new Song("ff", "ff", "ff", 6, 6, 6, 6, 6, 6);
    Song song7 = new Song("gg", "gg", "gg", 7, 7, 7, 7, 7, 7);
    Song song8 = new Song("hh", "hh", "hh", 8, 8, 8, 8, 8, 8);


    tree1.insert(song6);
    tree1.insert(song8);
    tree1.insert(song1);
    tree1.insert(song5);
    tree1.insert(song7);
    tree1.insert(song2);
    tree1.insert(song4);
    tree1.insert(song3);
    Backend be = new Backend(tree1);
    String input = "d\nq\n"; // Simulating command input
    TextUITester tester = new TextUITester(input);

    Frontend frontend = new Frontend(new Scanner(System.in), be);

    frontend.runCommandLoop();

    String output = tester.checkOutput();
    if (output.contains(
        "Top five most recent songs:")&& output.contains("hh") && output.contains("gg")&& output.contains("ff")&& output.contains("ee") && output.contains("dd")) {
    } else {
      Assertions.fail(output);

    }



  }

}
