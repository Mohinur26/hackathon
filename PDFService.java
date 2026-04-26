package org.example;

import java.io.FileWriter;
import java.io.IOException;

public class PDFService {

    public static void exportTopCandidate(Candidate c) {

        try {
            FileWriter writer = new FileWriter("TopCandidateReport.txt");

            writer.write("=== FINAL STAGE CANDIDATE ===\n\n");
            writer.write("Name: " + c.name + "\n");
            writer.write("Subject: " + c.subject + "\n");
            writer.write("Experience: " + c.experience + "\n\n");

            writer.write("Score: " + c.score + "\n\n");

            writer.write("Strengths:\n" + c.strengths + "\n\n");
            writer.write("Weaknesses:\n" + c.weaknesses + "\n\n");

            writer.write("Recommendation:\n" + c.recommendation + "\n");

            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}