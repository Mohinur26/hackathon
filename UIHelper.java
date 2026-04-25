package org.example;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class UIHelper {

    public static VBox createCard(Candidate c) {

        String color =
                c.score >= 80 ? "#22c55e" :
                        c.score >= 50 ? "#f59e0b" :
                                "#ef4444";

        VBox box = new VBox(6);

        box.setStyle(
                "-fx-background-color:white;" +
                        "-fx-padding:12;" +
                        "-fx-border-color:" + color + ";" +
                        "-fx-border-width:2;" +
                        "-fx-background-radius:10;"
        );

        Label name = new Label("👤 " + c.name);
        Label score = new Label("⭐️ Score: " + c.score);
        Label strengths = new Label("💪 Strengths:\n" + safe(c.strengths));
        Label weaknesses = new Label("⚠️ Weaknesses:\n" + safe(c.weaknesses));
        Label rec = new Label("✅ Recommendation: " + safe(c.recommendation));

        strengths.setWrapText(true);
        weaknesses.setWrapText(true);

        box.getChildren().addAll(name, score, strengths, weaknesses, rec);

        return box;
    }

    private static String safe(String text) {
        return (text == null || text.isEmpty()) ? "N/A" : text;
    }
}