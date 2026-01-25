package com.example.LeetcodeCRUD.Service;
import com.example.LeetcodeCRUD.dto.LeetCodeProblemRequestDTO;
import com.example.LeetcodeCRUD.dto.ProblemDetailDTO;
import com.example.LeetcodeCRUD.dto.ProblemHintDTO;
import com.example.LeetcodeCRUD.entity.LeetCodeProblem;
import com.example.LeetcodeCRUD.entity.ProblemDetail;
import com.example.LeetcodeCRUD.entity.ProblemHint;
import com.example.LeetcodeCRUD.repository.LeetCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.parsing.Problem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class LeetCodeService {
    @Autowired
    private LeetCodeRepository repository;

    //create the problem
    public LeetCodeProblem addProblem(LeetCodeProblemRequestDTO dto) {
        LeetCodeProblem problem = new LeetCodeProblem();
        problem.setTitle(dto.getTitle());
        problem.setDifficulty(
                LeetCodeProblem.Difficulty.valueOf(dto.getDifficulty())
        );
        problem.setTopicTag(dto.getTopicTag());
        problem.setSolvedDate(dto.getSolvedDate());
        problem.setNotes(dto.getNotes());

        //One to One
        if(dto.getProblemDetail()!=null){
            ProblemDetail problemDetail = new ProblemDetail();
            problemDetail.setApproach(dto.getProblemDetail().getApproach());
            problemDetail.setSpaceComplexity(dto.getProblemDetail().getSpaceComplexity());
            problemDetail.setTimeComplexity(dto.getProblemDetail().getTimeComplexity());
            problem.setProblemDetail(problemDetail);
        }
        //One to Many
        if(dto.getHints()!=null){
            for(ProblemHintDTO hintDTO :dto.getHints()){
                ProblemHint hint = new ProblemHint();
                hint.setHintText(hintDTO.getHintText());
                hint.setProblem(problem);
                problem.getHints().add(hint);
            }
        }
        return repository.save(problem);
    }

    // get all
    public List<LeetCodeProblem> getAllProblems() {

        return repository.findAll();
    }

    //get all by paging
    public Page<LeetCodeProblem> getAllProblems(int page, int size){
        Pageable pageable = PageRequest.of(page,size);
        return repository.findAll(pageable);
    }

    // get by id
    public LeetCodeProblem getProblemById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Problem not found with id " + id));
    }



    // update
    public LeetCodeProblem updateProblem(Long id, LeetCodeProblemRequestDTO updated) {

        LeetCodeProblem existing = getProblemById(id);

        existing.setTitle(updated.getTitle());
        existing.setDifficulty(LeetCodeProblem.Difficulty.valueOf(updated.getDifficulty()));
        existing.setTopicTag(updated.getTopicTag());
        existing.setSolvedDate(updated.getSolvedDate());
        existing.setNotes(updated.getNotes());


        if(updated.getProblemDetail()!=null) {
            if(existing.getProblemDetail()==null) {
                ProblemDetail detail = new ProblemDetail();
                detail.setApproach(updated.getProblemDetail().getApproach());
                detail.setTimeComplexity(updated.getProblemDetail().getTimeComplexity());
                detail.setSpaceComplexity(updated.getProblemDetail().getSpaceComplexity());
                existing.setProblemDetail(detail);
            }else{
                ProblemDetail detail = existing.getProblemDetail();
                detail.setApproach(updated.getProblemDetail().getApproach());
                detail.setTimeComplexity(updated.getProblemDetail().getTimeComplexity());
                detail.setSpaceComplexity(updated.getProblemDetail().getSpaceComplexity());
            }
        }

        if(updated.getHints()!=null){
            existing.getHints().clear(); // orphanRemoval = true;
            for(ProblemHintDTO hintDTO:updated.getHints()){
                ProblemHint hint = new ProblemHint();
                hint.setHintText(hintDTO.getHintText());
                hint.setProblem(existing);

                existing.getHints().add(hint); //adding in list
            }
        }

        return repository.save(existing);
    }

    // delete
    public void deleteProblem(Long id) {
        LeetCodeProblem problem = getProblemById(id);
        repository.delete(problem);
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
