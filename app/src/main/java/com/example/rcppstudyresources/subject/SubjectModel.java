package com.example.rcppstudyresources.subject;

public class SubjectModel {
    String subjectName, subjectCode;

    public SubjectModel(String subjectName, String subjectCode) {
        this.subjectName = subjectName;
        this.subjectCode = subjectCode;
    }

    public String getSubjectName() {
        return this.subjectName;
    }

    public String getSubjectCode() {
        return this.subjectCode;
    }
}
