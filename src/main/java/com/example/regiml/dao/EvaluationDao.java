package com.example.regiml.dao;

import com.example.regiml.model.Evaluation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EvaluationDao extends JpaRepository<Evaluation, String> {

    Page<Evaluation> findByModelId(String modelId, Pageable pageable);

    Page<Evaluation> findByAuthorId(String authorId, Pageable pageable);
}
