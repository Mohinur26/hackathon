package org.example;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.*;

public class Main extends Application {

    List<Candidate> candidates = new ArrayList<>();
    VBox content = new VBox(10);
    ListView<String> list = new ListView<>();

    String directorName = "";

    public void start(Stage stage) {

        TextField director = new TextField();
        TextField name = new TextField();
        TextField subject = new TextField();
        TextField exp = new TextField();
        TextArea skills = new TextArea();
        TextArea motivation = new TextArea();

        director.setPromptText("Director Name");
        name.setPromptText("Candidate Name");
        subject.setPromptText("Subject");
        exp.setPromptText("Experience");
        skills.setPromptText("Skills");
        motivation.setPromptText("Motivation");

        Button add = new Button("➕ Add");
        Button ai = new Button("🤖 AI Evaluate");
        Button rank = new Button("🏆 Ranking");
        Button chartBtn = new Button("📊 Analytics");
        Button export = new Button("📄 Export Top");

        String btnStyle =
                "-fx-background-color:#3b82f6;" +
                        "-fx-text-fill:white;" +
                        "-fx-background-radius:8;";

        add.setStyle(btnStyle);
        ai.setStyle(btnStyle);
        rank.setStyle(btnStyle);
        chartBtn.setStyle(btnStyle);
        export.setStyle(btnStyle);

        VBox sidebar = new VBox(10, ai, rank, chartBtn, export, new Label("Applicants"), list);
        sidebar.setStyle("-fx-background-color:#0f172a; -fx-padding:12; -fx-min-width:200;");

        VBox form = new VBox(8,
                new Label("Add Candidate"),
                director,
                name,
                subject,
                exp,
                skills,
                motivation,
                add
        );

        form.setStyle("-fx-background-color:white; -fx-padding:12; -fx-background-radius:10;");

        VBox center = new VBox(12, form, content);
        center.setStyle("-fx-background-color:#f1f5f9; -fx-padding:12;");

        HBox root = new HBox(sidebar, center);

        add.setOnAction(e -> {
            try {
                directorName = director.getText();

                int experience = exp.getText().isEmpty() ? 0 : Integer.parseInt(exp.getText());

                Candidate c = new Candidate(
                        name.getText(),
                        subject.getText(),
                        experience,
                        skills.getText(),
                        motivation.getText()
                );

                candidates.add(c);
                list.getItems().add(c.name);

                name.clear();
                subject.clear();
                exp.clear();
                skills.clear();
                motivation.clear();

            } catch (Exception ex) {
                System.out.println("Invalid input");
            }
        });

        ai.setOnAction(e -> {

            content.getChildren().clear();

            for (Candidate c : candidates) {

                new Thread(() -> {

                    String prompt =
                            "You are HR AI.\n" +
                                    "Return EXACT format:\n" +
                                    "Score: 0-100\n" +
                                    "Strengths:\n" +
                                    "Weaknesses:\n" +
                                    "Recommendation:\n\n" +
                                    c.profile();

                    String raw = AIService.ask(prompt);
                    String clean = extractContent(raw);

                    parse(c, clean);

                    Platform.runLater(() -> {
                        VBox card = UIHelper.createCard(c);

                        Label relation = new Label(
                                RelationDetector.check(c, directorName)
                        );

                        card.getChildren().add(relation);

                        content.getChildren().add(card);
                    });

                }).start();
            }
        });

        rank.setOnAction(e -> {
            content.getChildren().clear();

            candidates.stream()
                    .sorted((a, b) -> b.score - a.score)
                    .forEach(c -> {
                        VBox card = UIHelper.createCard(c);

                        Label relation = new Label(
                                RelationDetector.check(c, directorName)
                        );

                        card.getChildren().add(relation);

                        content.getChildren().add(card);
                    });
        });

        chartBtn.setOnAction(e -> {

            content.getChildren().clear();

            CategoryAxis x = new CategoryAxis();
            NumberAxis y = new NumberAxis();

            BarChart<String, Number> chart = new BarChart<>(x, y);

            XYChart.Series<String, Number> series = new XYChart.Series<>();

            for (Candidate c : candidates) {
                series.getData().add(new XYChart.Data<>(c.name, c.score));
            }

            chart.getData().add(series);
            content.getChildren().add(chart);
        });

        export.setOnAction(e -> {

            Candidate top = TopCandidateService.getTop(candidates);

            if (top != null) {
                PDFService.exportTopCandidate(top);
                System.out.println("Top candidate exported!");
            }
        });

        stage.setScene(new Scene(root, 1000, 700));
        stage.setTitle("AI Hiring System PRO");
        stage.show();
    }

    String extractContent(String json) {
        try {
            int start = json.indexOf("\"content\":\"") + 11;
            int end = json.indexOf("\"", start);
            return json.substring(start, end)
                    .replace("\\n", "\n")
                    .replace("\\\"", "\"");
        } catch (Exception e) {
            return "";
        }
    }

    void parse(Candidate c, String text) {

        try {
            String t = text.toLowerCase();

            int s = t.indexOf("score:");
            int st = t.indexOf("strengths:");
            int w = t.indexOf("weaknesses:");
            int r = t.indexOf("recommendation:");

            if (s == -1 || st == -1 || w == -1 || r == -1) throw new Exception();

            c.score = Integer.parseInt(
                    text.substring(s + 6, st).replaceAll("[^0-9]", "").trim()
            );

            c.strengths = text.substring(st + 10, w).trim();
            c.weaknesses = text.substring(w + 11, r).trim();
            c.recommendation = text.substring(r + 15).trim();

        } catch (Exception e) {
            c.score = 50;
            c.strengths = "Could not parse";
            c.weaknesses = "Could not parse";
            c.recommendation = "Maybe";
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
