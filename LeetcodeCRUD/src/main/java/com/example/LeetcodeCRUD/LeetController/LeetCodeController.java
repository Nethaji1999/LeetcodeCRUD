package com.example.LeetcodeCRUD.LeetController;
import com.example.LeetcodeCRUD.entity.LeetCodeProblem;
import com.example.LeetcodeCRUD.Service.LeetCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/leetcode")
public class LeetCodeController {
    @Autowired
    private LeetCodeService service;

    // CREATE
    @PostMapping("/problems")
    public ResponseEntity<LeetCodeProblem> addProblem(
            @RequestBody LeetCodeProblem problem) {
        return new ResponseEntity<>(service.addProblem(problem), HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping("/problems")
    public List<LeetCodeProblem> getAllProblems() {
        return service.getAllProblems();
    }

    // READ BY ID
    @GetMapping("/problems/{id}")
    public LeetCodeProblem getProblem(@PathVariable Long id) {
        return service.getProblemById(id);
    }

    // UPDATE
    @PutMapping("/problems/{id}")
    public LeetCodeProblem updateProblem(
            @PathVariable Long id,
            @RequestBody LeetCodeProblem problem) {
        return service.updateProblem(id, problem);
    }

    // DELETE
    @DeleteMapping("/problems/{id}")
    public ResponseEntity<String> deleteProblem(@PathVariable Long id) {
        service.deleteProblem(id);
        return ResponseEntity.ok("Problem deleted successfully");
    }

    // FILTER BY DIFFICULTY
    @GetMapping("/problems/difficulty/{level}")
    public List<LeetCodeProblem> byDifficulty(@PathVariable String level) {
        return service.getByDifficulty(level);
    }

    // STATS
    @GetMapping("/problems/stats/count")
    public Map<String, Integer> stats() {
        return service.countByDifficulty();
    }
}
