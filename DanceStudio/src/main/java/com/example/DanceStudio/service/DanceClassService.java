package com.example.DanceStudio.service;

import com.example.DanceStudio.model.dto.DanceClassDTO;
import com.example.DanceStudio.model.entity.DanceClassEntity;
import java.util.List;

public interface DanceClassService {

public DanceClassEntity create(DanceClassDTO dto);

    List<DanceClassEntity> getAll();

    DanceClassEntity getById(Long id);

    DanceClassEntity update(Long id, DanceClassDTO dto);

    void delete(Long id);
}

