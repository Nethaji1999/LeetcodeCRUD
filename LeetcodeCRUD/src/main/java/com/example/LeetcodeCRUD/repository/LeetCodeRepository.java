package com.example.LeetcodeCRUD.repository;
import com.example.LeetcodeCRUD.entity.LeetCodeProblem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LeetCodeRepository extends JpaRepository<LeetCodeProblem, Long>{

    List<LeetCodeProblem> findByDifficulty(LeetCodeProblem.Difficulty difficulty);
}
