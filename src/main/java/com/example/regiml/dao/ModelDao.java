package com.example.regiml.dao;

import com.example.regiml.model.Model;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ModelDao extends JpaRepository<Model, String> {

    Page<Model> findByOwnerId(String ownerId, Pageable pageable);

    @Query("select m from Model m where :tag member of m.tags")
    Page<Model> findByTag(@Param("tag") String tag, Pageable pageable);

    @Query(value = "select distinct t from Model m join m.tags t order by t",
            countQuery = "select count(distinct t) from Model m join m.tags t")
    Page<String> findDistinctTags(Pageable pageable);
}
