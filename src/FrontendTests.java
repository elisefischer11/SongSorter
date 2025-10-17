import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Scanner;

/**
 * This class tests the Frontend class.
 */
public class FrontendTests {

  /**
   * Test 1: Tests loadFile method.
   * 
   * @return true if all tests pass, false if otherwise.
   */
  @Test
  public void roleTest1() {
    // Create a new TextUITester instance with input commands
    TextUITester tester = new TextUITester("L\nQ\n");
    Scanner in = new Scanner(System.in);// Create a Scanner object to read input
    
    Frontend frontend = new Frontend(in, new Backend_Placeholder(new Tree_Placeholder()));
    frontend.runCommandLoop();
    // Check if the output contains the expected message 
    if (!tester.checkOutput().contains("Enter the name of the song CSV file to load: ") 
    ||  !tester.checkOutput().contains("File loaded successfully.")) {
       Assertions.fail();
    }
    

  }

  /**
   * Test 2: Tests getSongs method.
   * 
   * @return true if all tests pass, false if otherwise.
   */
  @Test
  public void roleTest2() {
    // Create a new TextUITester instance with input commands
    TextUITester tester = new TextUITester("G\n1\n3\nQ\n");
    Scanner in = new Scanner(System.in);// Create a Scanner object to read input

    Frontend frontend = new Frontend(in, new Backend_Placeholder(new Tree_Placeholder()));
    frontend.runCommandLoop();
    // Check if the output contains the expected message
    if (!tester.checkOutput()
        .contains("Enter the minimum Danceability value (or press enter to skip): ")
        || !tester.checkOutput()
            .contains("Enter the maximum Danceability value (or press enter to skip): ")) {
      Assertions.fail();
    }
    

  }

  /**
   * Test 3: Tests setFilter methods
   * 
   * @return true if all tests pass, false if otherwise.
   */
  @Test
  public void  roleTest3() {
    // Create a new TextUITester instance with input commands
    TextUITester tester = new TextUITester("F\n10\nD\nQ\n");
    Scanner in = new Scanner(System.in);// Create a Scanner object to read input
    // Create an instance of Frontend, passing in the Scanner and a new Backend_Placeholder with a 
    // Tree_Plaholder
    Frontend frontend = new Frontend(in, new Backend_Placeholder(new Tree_Placeholder()));
    frontend.runCommandLoop();
    // Check if the output contains the expected message
    if (!tester.checkOutput().contains("Top five most recent songs:")
        && !tester.checkOutput().contains(
            "Enter the filter threshold to filter songs (or press enter to clear the filter): ")) {
       Assertions.fail();
    }
    

  }

}
