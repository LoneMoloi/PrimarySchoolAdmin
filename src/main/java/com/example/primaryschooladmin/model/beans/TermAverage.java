package com.example.primaryschooladmin.model.beans;

public class TermAverage {
    private String term;
    private double averageMark;

    public TermAverage() {}

    public TermAverage(String term, double averageMark) {
        this.term = term;
        this.averageMark = averageMark;
    }

    public String getTerm() { return term; }
    public void setTerm(String term) { this.term = term; }

    public double getAverageMark() { return averageMark; }
    public void setAverageMark(double averageMark) { this.averageMark = averageMark; }
}
