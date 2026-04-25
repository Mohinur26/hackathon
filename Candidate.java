package org.example;

public class Candidate {

    public String name;
    public String subject;
    public int experience;
    public String skills;
    public String motivation;

    public int score;
    public String strengths;
    public String weaknesses;
    public String recommendation;

    public Candidate(String name, String subject, int experience, String skills, String motivation) {
        this.name = name;
        this.subject = subject;
        this.experience = experience;
        this.skills = skills;
        this.motivation = motivation;
    }

    public String profile() {
        return "Name: " + name +
                "\nSubject: " + subject +
                "\nExperience: " + experience +
                "\nSkills: " + skills +
                "\nMotivation: " + motivation;
    }
}