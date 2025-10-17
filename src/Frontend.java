import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Implements the provided FrontendInterface and provide the functionality described within the
 * comments provided with that interface.
 */
public class Frontend implements FrontendInterface {

  private Scanner in;
  private BackendInterface backend;

  /**
   * A constructor to create a Frontend
   * 
   * @param in
   * @param backend
   */
  public Frontend(Scanner in, BackendInterface backend) {
    this.in = in;
    this.backend = backend;
  }

  /**
   * Repeatedly gives the user an opportunity to issue new commands until they select Q to quit.
   * Uses the scanner passed to the constructor to read user input.
   */
  @Override
  public void runCommandLoop() {
    String cmd;
    do {
      displayMainMenu();
      cmd = in.nextLine().trim();

      switch (cmd.toLowerCase()) {
        // case "L":
        case "l":
          loadFile();
          break;
        // case "G":
        case "g":
          getSongs();
          break;
        // case "F":
        case "f":
          setFilter();
          break;
        // case "D":
        case "d":
          displayTopFive();
          break;
        // case "Q":
        case "q":
          break;
        default:
          System.out.println("Invalid command. Please enter L, G, F, D, or Q.");
      }
    } while (!cmd.equals("Q") && !cmd.equals("q"));
  }

  /**
   * Displays the menu of command options to the user. Giving the user the instructions of entering
   * L, G, F, D, or Q (case insensitive) to load a file, get songs, set filter, display the top
   * five, or quit.
   */
  @Override
  public void displayMainMenu() {
    System.out.println("Command Menu:");
    System.out.println("[L]: Load Song File");
    System.out.println("[G]: Get Songs");
    System.out.println("[F]: Set Filter");
    System.out.println("[D]: Display The Top Five");
    System.out.println("[Q]: Quit");
    System.out.println("Please enter your command: ");

  }

  /**
   * Provides text-based user interface for prompting the user to select the csv file that they
   * would like to load, provides feedback about whether this is successful vs any errors are
   * encountered. [L]oad Song File
   *
   * When the user enters a valid filename, the file with that name should be loaded. Uses the
   * scanner passed to the constructor to read user input and the backend passed to the constructor
   * to load the file provided by the user. If the backend indicates a problem with finding or
   * reading the file by throwing an IOException, a message is displayed to the user, and they will
   * be asked to enter a new filename.
   */
  @Override
public void loadFile() {
    // Prompt for the filename
    System.out.print("Enter the name of the song CSV file to load: ");
    
    // Ensure the scanner has input available before calling nextLine()
    if (!in.hasNextLine()) {
        System.out.println("Error: No input detected. Please try again.");
        return;
    }

    String filename = in.nextLine().trim();

    // Basic validation to ensure the filename is not empty and ends with ".csv"
    if (filename.isEmpty()) {
        System.out.println("Error: Filename cannot be empty. Please try again.");
        return;
    }

    if (!filename.endsWith(".csv")) {
        System.out.println("Error: Invalid file format. Please provide a .csv file.");
        return;
    }

    // Attempt to load the file via the backend
    try {
        backend.readData(filename); // Calls the backend placeholder
        System.out.println("File loaded successfully.");
    } catch (IOException e) {
        // Catch the exception and inform the user if there's an issue
        System.out.println("Error loading file: " + e.getMessage());
    }
}

  /**
   * Provides text-based user interface and error handling for retrieving a list of song titles that
   * are sorted by Danceability. The user should be given the opportunity to optionally specify a
   * minimum and/or maximum Danceability to limit the number of songs displayed to that range. [G]et
   * Songs by Danceability
   *
   * When the user enters only two numbers (pressing enter after each), the first of those numbers
   * should be interpreted as the minimum, and the second as the maximum Danceability. Uses the
   * scanner passed to the constructor to read user input and the backend passed to the constructor
   * to retrieve the list of sorted songs.
   */
  @Override
  public void getSongs() { 
   try {
    // prompt the user for the minimum Danceability value, or allow skipping by pressing enter.
    System.out.print("Enter the minimum Danceability value (or press enter to skip): ");
    String minInput = in.nextLine().trim();
    Integer minDanceability = minInput.isEmpty() ? null : Integer.parseInt(minInput);

    // prompt the user for the maximum Danceability value, or allow skipping by pressing enter.
    System.out.print("Enter the maximum Danceability value (or press enter to skip): ");
    String maxInput = in.nextLine().trim();
    Integer maxDanceability = maxInput.isEmpty() ? null : Integer.parseInt(maxInput);

    // Handle the case where no songs are found within the specified range.
    List<String> songs = backend.getRange(minDanceability, maxDanceability);
    if (songs.isEmpty()) {
      System.out.println("No songs found within the specified Danceability range.");
    } else {
      // Display the retrieved list of songs.
      System.out.println("Songs in the Danceability range:");
      for (String song : songs) {
        System.out.println(song);
      }
    }
  } catch (NumberFormatException e) {
        // Catch any invalid number input and inform the user.
        System.out.println("Invalid input. Please enter a valid number for Danceability.");
  }
}

  /**
   * Provides text-based user interface and error handling for setting a filter threshold. This and
   * future requests to retrieve songs will will only return the titles of songs that are smaller
   * than the user specified Speed. The user should also be able to clear any previously specified
   * filters. [F]ilter Songs by Speed
   *
   * When the user enters only a single number, that number should be used as the new filter
   * threshold. Uses the scanner passed to the constructor to read user input and the backend passed
   * to the constructor to set the filters provided by the user and retrieve songs that maths the
   * filter criteria.
   */
  @Override
  public void setFilter() {
   try {
    System.out
        .print("Enter the filter threshold to filter songs (or press enter to clear the filter): ");
    String speedInput = in.nextLine().trim(); // Read and trim the user input
    // Parse the input or assign null if the user pressed enter to clear the filter
    Integer filThres = speedInput.isEmpty() ? null : Integer.parseInt(speedInput);

    // If no songs match the filter, inform the user.
    List<String> filteredSongs = backend.setFilter(filThres);
    if (filteredSongs.isEmpty()) {
      System.out.println("No songs found below the Speed threshold.");
    } else {
      System.out.println("Filtered songs by Speed:");
      for (String song : filteredSongs) { // Loop and print each song that matches the filter
        System.out.println(song);
      }
    }
   } catch (NumberFormatException e) {
        // Catch any invalid number input and inform the user.
        System.out.println("Invalid input. Please enter a valid number for the Speed filter.");
   }
  }

  /**
   * Displays the titles of up to five of the most Recent songs within the previously set
   * Danceability range and smaller than the specified Speed. If there are no such songs, then this
   * method should indicate that and recommend that the user change their current range or filter
   * settings. [D]isplay five most Recent
   *
   * The user should not need to enter any input when running this command. Uses the backend passed
   * to the constructor to retrieve the list of up to five songs.
   */
  @Override
  public void displayTopFive() {
    // Retrieve the list of the top five most recent songs that match the filters.
    List<String> topFiveSongs = backend.fiveMost();
    // if no songs match the current filters, inform the user
    if (topFiveSongs.isEmpty()) {
      System.out.println("No songs match the current filters.");
    } else {
      // Display up to five most recent songs that match the filters.
      System.out.println("Top five most recent songs:");
      for (String song : topFiveSongs) { //Loop and print
        System.out.println(song);
      }
    }

  }

}
