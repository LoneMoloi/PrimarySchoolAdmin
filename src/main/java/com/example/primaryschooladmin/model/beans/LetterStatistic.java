package com.example.primaryschooladmin.model.beans;

public class LetterStatistic {
    private String letterGrade;
    private long count;

    public LetterStatistic() {}

    public LetterStatistic(String letterGrade, long count) {
        this.letterGrade = letterGrade;
        this.count = count;
    }

    public String getLetterGrade() { return letterGrade; }
    public void setLetterGrade(String letterGrade) { this.letterGrade = letterGrade; }

    public long getCount() { return count; }
    public void setCount(long count) { this.count = count; }
}
