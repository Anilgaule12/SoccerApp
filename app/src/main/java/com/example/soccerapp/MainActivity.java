package com.example.soccerapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect to the UI element we created in activity_main.xml
        TextView display = findViewById(R.id.displayArea);
        StringBuilder results = new StringBuilder();

        try {
            // 1. Requirement: Use Generic Repository [cite: 23, 25, 49]
            // Managing a collection of Team entities
            Repository<Team> teamRepo = new Repository<>();

            // Populate repository using sample data [cite: 64]
            List<Team> sampleTeams = DataProvider.createSampleTeams();
            sampleTeams.forEach(team -> teamRepo.add(team));

            // 2. Requirement: Use Lambda for Sorting [cite: 37, 48, 53]
            // Sort teams alphabetically by name using a Lambda Comparator
            List<Team> allTeams = teamRepo.getAll();
            allTeams.sort((t1, t2) -> t1.getName().compareTo(t2.getName()));

            results.append("--- All Teams (Sorted via Lambda) ---\n");

            // 3. Requirement: Use Custom Iterator for traversal [cite: 29, 41, 53]
            // Using the TeamIterator to go through the sorted list
            TeamIterator iter = new TeamIterator(allTeams);
            while(iter.hasNext()) {
                Team current = iter.next();
                results.append("- ").append(current.getName())
                        .append(" (").append(current.country).append(")\n");
            }

            // 4. Requirement: Use Lambda for Filtering [cite: 36, 47, 53]
            // Filtering the collection to find only teams from Spain
            results.append("\n--- Spanish Teams (Filtered via Lambda) ---\n");
            List<Team> spanishTeams = teamRepo.filter(t -> t.country.equalsIgnoreCase("Spain"));

            // Using Stream API/Lambda to display filtered results [cite: 37]
            spanishTeams.forEach(t -> results.append("✓ ").append(t.getName()).append("\n"));

        } catch (Exception e) {
            results.append("Error processing data: ").append(e.getMessage());
        }

        // Display the final output on the app screen
        display.setText(results.toString());
    }
}