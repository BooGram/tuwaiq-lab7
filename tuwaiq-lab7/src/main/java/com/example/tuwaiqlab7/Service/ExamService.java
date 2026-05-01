package com.example.tuwaiqlab7.Service;

import com.example.tuwaiqlab7.Model.Course;
import com.example.tuwaiqlab7.Model.Exam;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ExamService {

    private ArrayList<Exam> exams = new ArrayList<>();



    public ArrayList<Exam> getExams() {
        return exams;
    }

    public boolean addExam(Exam exam) {
        for (int i = 0; i < exams.size(); i++) {
            if (exams.get(i).getId().equals(exam.getId())) {
                return false;
            }
        }
        exams.add(exam);
        return true;
    }
    public boolean updateExam(int id, Exam exam) {
        for (int i = 0; i < exams.size(); i++) {
            if (exams.get(i).getId().equals(id)) {
                exams.set(i, exam);
                return true;
            }
        }
        return false;
    }

    public boolean deleteExam(int id) {
        for (int i = 0; i < exams.size(); i++) {
            if (exams.get(i).getId().equals(id)) {
                exams.remove(i);
                return true;
            }
        }
        return false;
    }

    public double getAverageMarks() {
        if (exams.isEmpty()){
            return 0;
        }
        double sum = 0;
        for (Exam e : exams) {
            sum += e.getTotalMarks();
        }
        return sum / exams.size();
    }

    public ArrayList<Exam> searchExams(String keyword) {
        ArrayList<Exam> results = new ArrayList<>();
        for (Exam e : exams) {
            if (e.getTitle().equalsIgnoreCase(keyword)){
                results.add(e);
            }
        }
        return results;
    }
    public boolean updateTitle(Integer id, String newTitle) {
        for (Exam e : exams) {
            if (e.getId().equals(id)) {
                e.setTitle(newTitle);
                return true;
            }
        }
        return false;
    }
    public ArrayList<Exam> getHighExams(double threshold) {
        ArrayList<Exam> topExams = new ArrayList<>();
        for (Exam e : exams) {
            if (e.getTotalMarks() >= threshold) {
                topExams.add(e);
            }
        }
        return topExams;
    }
}
