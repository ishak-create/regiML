package com.example.regiml.service;

import com.example.regiml.dao.EvaluationDao;
import com.example.regiml.dao.ModelDao;
import com.example.regiml.dao.UserDao;
import com.example.regiml.dto.EvaluationCreate;
import com.example.regiml.dto.EvaluationResponse;
import com.example.regiml.dto.ListResponse;
import com.example.regiml.exception.BodyNotValidException;
import com.example.regiml.exception.ResourceNotFoundException;
import com.example.regiml.model.Evaluation;
import com.example.regiml.model.Model;
import com.example.regiml.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class EvaluationService {
    private final EvaluationDao evaluations;
    private final ModelDao models;
    private final UserDao users;

    @Transactional(readOnly = true)
    public ListResponse<EvaluationResponse> list(int page, int limit) {
        return PagedResults.toList(evaluations.findAll(PagedResults.byPublishDate(page, limit)),
                EvaluationResponse::from);
    }

    @Transactional(readOnly = true)
    public ListResponse<EvaluationResponse> listByModel(String modelId, int page, int limit) {
        if (!models.existsById(modelId)) {
            throw new ResourceNotFoundException("Model " + modelId + " not found");
        }
        return PagedResults.toList(evaluations.findByModelId(modelId, PagedResults.byPublishDate(page, limit)),
                EvaluationResponse::from);
    }

    @Transactional(readOnly = true)
    public ListResponse<EvaluationResponse> listByUser(String userId, int page, int limit) {
        if (!users.existsById(userId)) {
            throw new ResourceNotFoundException("User " + userId + " not found");
        }
        return PagedResults.toList(evaluations.findByAuthorId(userId, PagedResults.byPublishDate(page, limit)),
                EvaluationResponse::from);
    }

    public EvaluationResponse create(EvaluationCreate in) {
        User author = users.findById(in.getAuthor())
                .orElseThrow(() -> new BodyNotValidException("author: user " + in.getAuthor() + " does not exist"));
        Model model = models.findById(in.getModel())
                .orElseThrow(() -> new BodyNotValidException("model: model " + in.getModel() + " does not exist"));
        Evaluation e = new Evaluation();
        e.setMetric(in.getMetric());
        e.setValue(in.getValue());
        e.setDatasetName(in.getDatasetName());
        e.setComment(in.getComment());
        e.setAuthor(author);
        e.setModel(model);
        return EvaluationResponse.from(evaluations.save(e));
    }

    public void delete(String id) {
        Evaluation e = evaluations.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evaluation " + id + " not found"));
        evaluations.delete(e);
    }
}
