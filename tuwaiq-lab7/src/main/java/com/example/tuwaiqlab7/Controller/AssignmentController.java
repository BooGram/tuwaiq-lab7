package com.example.tuwaiqlab7.Controller;

import com.example.tuwaiqlab7.Model.Assignment;
import com.example.tuwaiqlab7.Service.AssignmentService;
import com.example.tuwaiqlab7.Service.CourseService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/assignment")
@AllArgsConstructor
public class AssignmentController {
    private final AssignmentService assignmentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAssignments() {
        return ResponseEntity.status(200).body(assignmentService.getAssignments());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAssignment(@Valid @RequestBody Assignment assignment) {
        assignmentService.addAssignment(assignment);
        return ResponseEntity.status(201).body("Assignment added successfully");
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAssignment(@PathVariable Integer id, @Valid @RequestBody Assignment assignment) {
        boolean isUpdated = assignmentService.updateAssignment(id, assignment);
        if (isUpdated) {
            return ResponseEntity.status(200).body("Assignment updated");
        }
        return ResponseEntity.status(404).body("Assignment not found");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAssignment(@PathVariable Integer id) {
        boolean isDeleted = assignmentService.deleteAssignment(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body("Assignment deleted");
        }
        return ResponseEntity.status(404).body("Assignment not found");
    }


    @GetMapping("/overdue/{date}")
    public ResponseEntity<?> getOverdue(@PathVariable LocalDate date) {
        ArrayList<Assignment> overdue = assignmentService.getOverdue(date);
        return ResponseEntity.status(200).body(overdue);
    }

    @PutMapping("/extend/{id}/{days}")
    public ResponseEntity<?> extendDeadline(@PathVariable Integer id, @PathVariable int days) {
        boolean isExtended = assignmentService.extendDeadline(id, days);
        if (isExtended) {
            return ResponseEntity.status(200).body("Deadline extended successfully");
        }
        return ResponseEntity.status(404).body("Assignment not found");
    }

    @GetMapping("/count/{keyword}")
    public ResponseEntity<?> countByName(@PathVariable String keyword) {
        int count = assignmentService.countByName(keyword);
        return ResponseEntity.status(200).body("Found " + count + " assignments matching: " + keyword);
    }

    @GetMapping("/nearest")
    public ResponseEntity<?> findNearest() {
        Assignment nearest = assignmentService.findNearest();
        if (nearest != null) {
            return ResponseEntity.status(200).body(nearest);
        }
        return ResponseEntity.status(404).body("No assignments available");
    }
}
