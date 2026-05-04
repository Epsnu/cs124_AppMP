package edu.illinois.cs.cs124.ay2023.mp.models;

import androidx.annotation.NonNull;
import org.jetbrains.annotations.NotNull;
import java.util.ArrayList;
import java.util.List;

/**
 * Model holding the course summary information shown in the summary list.
 *
 * @noinspection unused
 */
public class Summary implements Comparable<Summary> {
  private String subject;

  /**
   * Get the subject for this Summary.
   *
   * @return the subject for this Summary
   */
  @NotNull
  public final String getSubject() {
    return subject;
  }

  private String number;

  /**
   * Get the number for this Summary.
   *
   * @return the number for this Summary
   */
  @NotNull
  public final String getNumber() {
    return number;
  }

  private String label;

  /**
   * Get the label for this Summary.
   *
   * @return the label for this Summary
   */
  @NotNull
  public final String getLabel() {
    return label;
  }

  /** Create an empty Summary. */
  public Summary() {}

  /**
   * Create a Summary with the provided fields.
   *
   * @param setSubject the department for this Summary
   * @param setNumber the number for this Summary
   * @param setLabel the label for this Summary
   */
  public Summary(@NonNull String setSubject, @NonNull String setNumber, @NotNull String setLabel) {
    subject = setSubject;
    number = setNumber;
    label = setLabel;
  }

  /** {@inheritDoc} */
  @NonNull
  @Override
  public String toString() {
    return subject + " " + number + ": " + label;
  }

  @Override
  public int compareTo(Summary o) {
    int numInt = Integer.parseInt(number);
    int numIntPassed = Integer.parseInt(o.number);
    if (numInt > numIntPassed) {
      return 1;
    } else if (numInt < numIntPassed) {
      return -1;
    }
    return subject.compareTo(o.subject);
  }


  public static List<Summary> filter(List<Summary> list, String filter) {

    //Declaring new List as output of filter fcn
    List<Summary> filteredList = new ArrayList<>();

    //Checking if summary list is either null or empty
    if (list == null) {
      return null;
    } else if (list.size() == 0) {
      return filteredList;
    }

    //Check every Summary in the list to see if its title contains the filter
    String filt = filter.trim().toUpperCase();
    for (int i = 0; i < list.size(); i++) {
      Summary l = list.get(i);
      String lHasFilt = l.toString().toUpperCase();
      if (lHasFilt.contains(filt)) {
        filteredList.add(l);
      }
    }

    //Sorting the filtered list as per our compareTo method
    filteredList.sort(Summary::compareTo);

    //Sorting the filtered list to give priority
    // to the Summaries that include the filter key closest to the start
    filteredList.sort((first, second) -> {
      //split the summaries then compare the lengths of the first element
      String[] firstArr = first.toString().toUpperCase().split(filt);
      String[] secondArr = second.toString().toUpperCase().split(filt);
      return firstArr[0].length() - secondArr[0].length();
    });
    return filteredList;
  }
}

