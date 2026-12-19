package com.example.regiml.service;

import com.example.regiml.dao.ModelDao;
import com.example.regiml.dao.UserDao;
import com.example.regiml.dto.*;
import com.example.regiml.exception.BodyNotValidException;
import com.example.regiml.exception.ResourceNotFoundException;
import com.example.regiml.model.Model;
import com.example.regiml.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;

@Service
@RequiredArgsConstructor
@Transactional
public class ModelService {
    private final ModelDao models;
    private final UserDao users;

    @Transactional(readOnly = true)
    public ListResponse<ModelPreview> list(int page, int limit) {
        return PagedResults.toList(models.findAll(PagedResults.byPublishDate(page, limit)), ModelPreview::from);
    }

    @Transactional(readOnly = true)
    public ListResponse<ModelPreview> listByUser(String userId, int page, int limit) {
        if (!users.existsById(userId)) {
            throw new ResourceNotFoundException("User " + userId + " not found");
        }
        return PagedResults.toList(models.findByOwnerId(userId, PagedResults.byPublishDate(page, limit)),
                ModelPreview::from);
    }

    @Transactional(readOnly = true)
    public ListResponse<ModelPreview> listByTag(String tag, int page, int limit) {
        return PagedResults.toList(models.findByTag(tag, PagedResults.byPublishDate(page, limit)),
                ModelPreview::from);
    }

    @Transactional(readOnly = true)
    public ModelFull get(String id) {
        return ModelFull.from(find(id));
    }

    public ModelFull create(ModelCreate in) {
        User owner = users.findById(in.getOwner())
                .orElseThrow(() -> new BodyNotValidException("owner: user " + in.getOwner() + " does not exist"));
        Model m = new Model();
        m.setName(in.getName());
        m.setDescription(in.getDescription());
        m.setFramework(in.getFramework());
        m.setVersion(in.getVersion());
        m.setArtifactUrl(in.getArtifactUrl());
        m.setDownloads(in.getDownloads() == null ? 0 : in.getDownloads());
        m.setTags(in.getTags() == null ? new HashSet<>() : new HashSet<>(in.getTags()));
        m.setOwner(owner);
        return ModelFull.from(models.save(m));
    }

    public ModelFull update(String id, ModelUpdate in) {
        Model m = find(id);
        if (in.getName() != null) m.setName(in.getName());
        if (in.getDescription() != null) m.setDescription(in.getDescription());
        if (in.getFramework() != null) m.setFramework(in.getFramework());
        if (in.getVersion() != null) m.setVersion(in.getVersion());
        if (in.getArtifactUrl() != null) m.setArtifactUrl(in.getArtifactUrl());
        if (in.getDownloads() != null) m.setDownloads(in.getDownloads());
        if (in.getTags() != null) m.setTags(new HashSet<>(in.getTags()));
        return ModelFull.from(models.save(m));
    }

    /** Supprime le modèle ; ses évaluations partent avec lui (CascadeType.REMOVE). */
    public void delete(String id) {
        models.delete(find(id));
    }

    private Model find(String id) {
        return models.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Model " + id + " not found"));
    }
}
