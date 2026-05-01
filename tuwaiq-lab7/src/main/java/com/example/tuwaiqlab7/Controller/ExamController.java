package com.example.tuwaiqlab7.Controller;

import com.example.tuwaiqlab7.Model.Exam;
import com.example.tuwaiqlab7.Service.ExamService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/exam")
@AllArgsConstructor
public class ExamController {

    private final ExamService examService;

    @GetMapping("/get")
    public ResponseEntity<?> getExams() { return ResponseEntity.status(200).body(examService.getExams()); }

    @PostMapping("/add")
    public ResponseEntity<?> addExam(@Valid @RequestBody Exam exam) {
        examService.addExam(exam);
        return ResponseEntity.status(201).body("Exam added");
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateExam(@PathVariable Integer id, @Valid @RequestBody Exam exam) {
        boolean isUpdated = examService.updateExam(id, exam);
        if (isUpdated) {
            return ResponseEntity.status(200).body("Exam updated successfully");
        }
        return ResponseEntity.status(404).body("Exam not found");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteExam(@PathVariable Integer id) {
        boolean isDeleted = examService.deleteExam(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body("Exam deleted successfully");
        }
        return ResponseEntity.status(404).body("Exam not found");
    }

    @GetMapping("/filter-marks/{min}")
    public ResponseEntity<?> getHighMarks(@PathVariable Double min) {
        return ResponseEntity.status(200).body(examService.getHighExams(min));
    }

    @GetMapping("/average")
    public ResponseEntity<?> getAverage() {
        return ResponseEntity.status(200).body(examService.getAverageMarks());
    }

    @PutMapping("/update-title/{id}/{newTitle}")
    public ResponseEntity<?> updateTitle(@PathVariable Integer id, @PathVariable String newTitle) {
        examService.updateTitle(id, newTitle);
        return ResponseEntity.status(200).body("Title updated");
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<?> search(@PathVariable String keyword) {
        return ResponseEntity.status(200).body(examService.searchExams(keyword));
    }

}
