package edu.illinois.cs.cs124.ay2023.mp.activities;

import static edu.illinois.cs.cs124.ay2023.mp.helpers.Helpers.OBJECT_MAPPER;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Scanner;
import edu.illinois.cs.cs124.ay2023.mp.R;
import edu.illinois.cs.cs124.ay2023.mp.models.Course;
import edu.illinois.cs.cs124.ay2023.mp.models.Summary;
import edu.illinois.cs.cs124.ay2023.mp.network.Client;

public class CourseActivity extends AppCompatActivity {
  //Finish Class!
  @Override
  protected void onCreate(@Nullable Bundle unused) {
    super.onCreate(unused);

    // Set up UI
    setContentView(R.layout.activity_course);
    TextView descriptionTextView = findViewById(R.id.description);

    // Get intent that started activity and deserialize into summary
    String summaryJSON = getIntent().getStringExtra("summary");
    Summary summary;
    try {
      summary = OBJECT_MAPPER.readValue(summaryJSON, Summary.class);
    } catch (JsonProcessingException e) {
      throw new IllegalStateException();
    }

    String descrip = "banana";
    try {
      //noinspection CharsetObjectCanBeUsed
      String json =
          new Scanner(Client.class.getResourceAsStream("/courses.json"),
              "UTF-8").useDelimiter("\\A").next();

      JsonNode nodes = OBJECT_MAPPER.readTree(json);
      for (JsonNode node : nodes) {
        Course temp = OBJECT_MAPPER.readValue(node.toString(), Course.class);
        if (temp.getSubject().equals(summary.getSubject())
            && temp.getNumber().equals(summary.getNumber())) {
          descrip = temp.getDescription();
          break;
        }
      }
    } catch (JsonProcessingException e) {
      throw new IllegalStateException();
    }

    String disp = summary.toString() + " " + descrip;

    // Display summary + description (or Course)
    runOnUiThread(() -> {
      descriptionTextView.setText(disp);
    });
    // Load this activity's layout and set the title

    setTitle("Search Courses");
    //retrieve the intent that started this activity, get summary, and deserialize
    //once we have a summary, make the request using the client for course details
    //once the request continues, update the UI with details about the course
  }
}
