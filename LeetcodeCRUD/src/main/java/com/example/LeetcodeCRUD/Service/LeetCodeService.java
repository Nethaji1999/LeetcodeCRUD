package com.example.LeetcodeCRUD.Service;
import com.example.LeetcodeCRUD.entity.LeetCodeProblem;
import com.example.LeetcodeCRUD.repository.LeetCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class LeetCodeService {
    @Autowired
    private LeetCodeRepository repository;

    //create the problem
    public LeetCodeProblem addProblem(LeetCodeProblem problem) {
        return repository.save(problem);
    }

    // get all
    public List<LeetCodeProblem> getAllProblems() {
        return repository.findAll();
    }

    // get by id
    public LeetCodeProblem getProblemById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Problem not found with id " + id));
    }

    // update
    public LeetCodeProblem updateProblem(Long id, LeetCodeProblem updated) {
        LeetCodeProblem existing = getProblemById(id);

        existing.setTitle(updated.getTitle());
        existing.setDifficulty(updated.getDifficulty());
        existing.setTopicTag(updated.getTopicTag());
        existing.setSolvedDate(updated.getSolvedDate());
        existing.setNotes(updated.getNotes());

        return repository.save(existing);
    }

    // delete
    public void deleteProblem(Long id) {
        repository.deleteById(id);
    }

    // FILTER BY DIFFICULTY
    public List<LeetCodeProblem> getByDifficulty(String level) {
        LeetCodeProblem.Difficulty difficulty =
                LeetCodeProblem.Difficulty.valueOf(level.toUpperCase());
        return repository.findByDifficulty(difficulty);
    }

    // count by difficulty
    public Map<String, Integer> countByDifficulty() {
        List<LeetCodeProblem> problems = repository.findAll();

        int easy = 0, medium = 0, hard = 0;

        for (LeetCodeProblem p : problems) {
            if (p.getDifficulty() == LeetCodeProblem.Difficulty.EASY)
                easy++;
            else if (p.getDifficulty() == LeetCodeProblem.Difficulty.MEDIUM)
                medium++;
            else
                hard++;
        }

        Map<String, Integer> result = new HashMap<>();
        result.put("EASY", easy);
        result.put("MEDIUM", medium);
        result.put("HARD", hard);

        return result;
    }
}
