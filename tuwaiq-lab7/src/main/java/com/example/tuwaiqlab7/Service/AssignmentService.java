package com.example.tuwaiqlab7.Service;

import com.example.tuwaiqlab7.Model.Assignment;
import com.example.tuwaiqlab7.Model.Course;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class AssignmentService {
    ArrayList<Assignment> assignments = new ArrayList<>();


    public ArrayList<Assignment> getAssignments() {
        return assignments;
    }

    public boolean addAssignment(Assignment assignment) {
        for (int i = 0; i < assignments.size(); i++) {
            if (assignments.get(i).getId().equals(assignment.getId())) {
                return false;
            }
        }
        assignments.add(assignment);
        return true;
    }

    public boolean updateAssignment(Integer id, Assignment assignment) {
        for (int i = 0; i < assignments.size(); i++) {
            if (assignments.get(i).getId().equals(id)) {
                assignments.set(i, assignment);
                return true;
            }
        }
        return false;
    }

    public boolean deleteAssignment(Integer id) {
        for (int i = 0; i < assignments.size(); i++) {
            if (assignments.get(i).getId().equals(id)) {
                assignments.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Assignment> getOverdue(LocalDate today) {
        ArrayList<Assignment> overdue = new ArrayList<>();
        for (Assignment a : assignments) {
            if (a.getDeadline().isBefore(today) || a.getDeadline().isEqual(today)) {
                overdue.add(a);
            }
        }
        return overdue;
    }

    public boolean extendDeadline(Integer id, int days) {
        for (Assignment a : assignments) {
            if (a.getId().equals(id)) {
                a.setDeadline(a.getDeadline().plusDays(days));
                return true;
            }
        }
        return false;
    }

    public int countByName(String keyword) {
        int count = 0;
        for (Assignment a : assignments) {
            if (a.getName().contains(keyword)) {
                count++;
            }
        }
        return count;
    }

    public Assignment findNearest() {
        if (assignments.isEmpty()) return null;
        Assignment nearest = assignments.get(0);
        for (Assignment a : assignments) {
            if (a.getDeadline().isBefore(nearest.getDeadline())) {
                nearest = a;
            }
        }
        return nearest;
    }
}
