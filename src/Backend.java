import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Backend implements BackendInterface {

  private IterableSortedCollection<Song> tree;

  private List<Song> currList = new ArrayList<>();
  private Integer lastLow = null;
  private Integer lastHigh = null;


  /**
   * constructor All methods below must use the provided tree to store, sort, and iterate through
   * songs. This will enable you to create some tests that use the placeholder tree, and others that
   * make use of a working tree.
   * 
   * @param tree
   */
  public Backend(IterableSortedCollection<Song> tree) {
    this.tree = tree;
    // initalizes a list of songs ranked in order by dancability values
    currList = getCurrList();

    // by calling getRange right away currList will be updated with all songs in the tree
    // ranked by dancability
  }

  /**
   * This is a private helper method to return a sorted list of songs in the tree ranked by
   * danceability
   * 
   * @return a list of songs
   */
  private List<Song> getCurrList() {
    List<Song> songList = new ArrayList<>();
    for (Song song : tree) {
      songList.add(song);
    }
    songList
        .sort((song1, song2) -> Integer.compare(song1.getDanceability(), song2.getDanceability()));

    return songList;
  }

  /**
   * Loads data from the .csv file referenced by filename. You can rely on the exact headers found
   * in the provided songs.csv, but you should not rely on them always being presented in this order
   * or on there not being additional columns describing other song qualities. After reading songs
   * from the file, the songs are inserted into the tree passed to the constructor.
   * 
   * Headers in songs.csv: title,artist,top genre,year,bpm,nrgy,dnce,dB,live,val,dur,acous,spch,pop
   * 
   * @param filename is the name of the csv file to load data from
   * @throws IOException when there is trouble finding/reading file
   */
  @Override
  public void readData(String filename) throws IOException {
    try {
      FileReader filereader = new FileReader(filename);
      Scanner lineScr = new Scanner(filereader);
      // Scanner inLineScr ;

      if (lineScr.hasNextLine()) {
        String headers = lineScr.nextLine();
        ArrayList<String> headersArray = lineToArray(headers);
        // String [] headersArray = headers.split(",");
        Map<String, Integer> headerIndexMap = new HashMap<>();
        for (int i = 0; i < headersArray.size(); ++i) {
          headerIndexMap.put(headersArray.get(i).trim(), i);
        }

        // scr.useDelimiter(",");
        while (lineScr.hasNextLine()) {
          String currSong = lineScr.nextLine();
          ArrayList<String> thisSong = lineToArray(currSong);

          // Use header index map to initalize all potiential parameters for constructing a song
          String title = thisSong.get(headerIndexMap.get("title")).trim();
          String artist = thisSong.get(headerIndexMap.get("artist")).trim();
          String genre = thisSong.get(headerIndexMap.get("top genre")).trim();
          int year = Integer.parseInt(thisSong.get(headerIndexMap.get("year")).trim());
          int bpm = Integer.parseInt(thisSong.get(headerIndexMap.get("bpm")).trim());
          int energy = Integer.parseInt(thisSong.get(headerIndexMap.get("nrgy")).trim());
          int danceability = Integer.parseInt(thisSong.get(headerIndexMap.get("dnce")).trim());
          int loudness = Integer.parseInt(thisSong.get(headerIndexMap.get("dB")).trim());
          int liveness = Integer.parseInt(thisSong.get(headerIndexMap.get("live")).trim());
          tree.insert(
              new Song(title, artist, genre, year, bpm, energy, danceability, loudness, liveness));

          
        }
        currList = getCurrList();

      }

      // read headers into array
      lineScr.close();
      filereader.close();


    } catch (IOException e) {
	//this method should throw a IO exception if there is trouble reading or finding the file
	throw new IOException (e.getMessage());
    }



  }

  /**
   * private helper method that takes a line read by Scanner and turns it into an array this should
   * follow correct CSV formatting
   * 
   * @param line
   * @return
   */
  private ArrayList<String> lineToArray(String line) {
    ArrayList<String> returnArray = new ArrayList<>();
    int returnIndex = 0;
    int quots = 0;
    int lastComma = 0;
    for (int i = 0; i < line.length(); ++i) {
      if (line.charAt(i) == ('"')) {
        quots = quots + 1;
      }
      if (line.charAt(i) == (',')) {
        if (quots % 2 == 0) {
          // this comma separates two attributes
          String subLine = line.substring(lastComma, i).trim();
          // check if the name had quotes to indicate
          if (subLine.startsWith("\"") && subLine.endsWith("\"")) {
            subLine = subLine.substring(1, subLine.length() - 1);
            // this is to replace the double quotes with single to properally
            // change from CSV formatting to the actual data entry we want !!
            subLine = subLine.replace("\"\"", "\"");
          }


          returnArray.add(subLine);
          returnIndex = returnIndex + 1;
          lastComma = i + 1;
        }
      }


    }
    // add last element
    if (lastComma < line.length()) {
      returnArray.add(line.substring(lastComma).trim());
    }

   

    return returnArray;
  }

  /**
   * Retrieves a list of song titles from the tree passed to the contructor. The songs should be
   * ordered by the songs' Danceability, and that fall within the specified range of Danceability
   * values. This Danceability range will also be used by future calls to the setFilter and getmost
   * Recent methods.
   *
   * If a Speed filter has been set using the setFilter method below, then only songs that pass that
   * filter should be included in the list of titles returned by this method.
   *
   * When null is passed as either the low or high argument to this method, that end of the range is
   * understood to be unbounded. For example, a null high argument means that there is no maximum
   * Danceability to include in the returned list.
   *
   * @param low  is the minimum Danceability of songs in the returned list
   * @param high is the maximum Danceability of songs in the returned list
   * @return List of titles for all songs from low to high, or an empty list when no such songs have
   *         been loaded
   */
  @Override
  public List<String> getRange(Integer low, Integer high) {
    lastLow = low;
    lastHigh = high;
    // List<Song> songList = new ArrayList<>();
    List<String> songTitleList = new ArrayList<>();
    // for(Song song:tree) {
    // songList.add(song);
    // }

    if (low != null) {
      // if there is a low bound filter through the list and remove those that are outside of it
      for (int i = currList.size() - 1; i >= 0; --i) {
        if (currList.get(i).getDanceability() < low) {
          currList.remove(i);
        }
      }
    }

    if (high != null) {
      // if there is a high bound filter through and remove those outside of the bound
      for (int i = currList.size() - 1; i >= 0; --i) {
        if (currList.get(i).getDanceability() > high) {
          currList.remove(i);

        }
      }
    }



    currList.sort((song1, song2) -> Integer.compare(song1.getDanceability(), song2.getDanceability()));
    for (Song song : currList) {
      songTitleList.add(song.getTitle());
    }
   
    return songTitleList;
  }

  /**
   * Retrieves a list of song titles that have a Speed that is smaller than the specified threshold.
   * Similar to the getRange method: this list of song titles should be ordered by the songs'
   * Danceability, and should only include songs that fall within the specified range of
   * Danceability values that was established by the most recent call to getRange. If getRange has
   * not previously been called, then no low or high Danceability bound should be used. The filter
   * set by this method will be used by future calls to the getRange and getmost Recent methods.
   *
   * When null is passed as the threshold to this method, then no Speed threshold should be used.
   * This effectively clears the filter.
   *
   * @param threshold filters returned song titles to only include songs that have a Speed that is
   *                  smaller than this threshold.
   * @return List of titles for songs that meet this filter requirement, or an empty list when no
   *         such songs have been loaded
   */
  @Override
  public List<String> setFilter(Integer threshold) {
    List<String> songTitleList = new ArrayList<>();

    // I am using a private varible to keep track of the changes that setFilter and
    // getRange make to my list of Songs. When this method says that when null is passed it
    // effectivally clears the filter then I should bring back all the orig songs using only
    // RangeList
    if (threshold == null) {
      currList = getCurrList();
      // redoes the last call to get Range
      return getRange(lastLow, lastHigh);
    }

    // if the threshold is not null then set the filiter
    for (int i = currList.size() - 1; i >= 0; --i) {
      if (currList.get(i).getBPM() >= threshold) {
        currList.remove(i);
      }
    }
    for (Song song : currList) {
      songTitleList.add(song.getTitle());
    }

    return songTitleList;
  }

  /**
   * This method returns a list of song titles representing the five most Recent songs that both
   * fall within any attribute range specified by the most recent call to getRange, and conform to
   * any filter set by the most recent call to setFilter. The order of the song titles in this
   * returned list is up to you.
   *
   * If fewer than five such songs exist, return all of them. And return an empty list when there
   * are no such songs.
   *
   * @return List of five most Recent song titles
   */
  @Override
  public List<String> fiveMost() {
    List<Song> fiveMost = new ArrayList<>();
    List<String> fiveMostTitles = new ArrayList<>();
    
    for (int i = 0; i < currList.size(); ++i) {
      fiveMost.add(currList.get(i));
    }
    // sort fiveMost by date
    // largest date first in list
   fiveMost.sort((song2, song1) -> Integer.compare(song1.getYear(), song2.getYear()));
    // Hopefully
    for (Song song : fiveMost) {
      fiveMostTitles.add(song.getTitle());
    }

    // the order of the songs returned will be most recent to least
    if (fiveMostTitles.size() < 5) {
      return fiveMostTitles;
    }

    return fiveMostTitles.subList(0, 5);
  }


}
