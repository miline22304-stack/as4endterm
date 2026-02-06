package com.example.DanceStudio.service.impl;

import com.example.DanceStudio.model.dto.DanceClassDTO;
import com.example.DanceStudio.model.entity.DanceClassEntity;
import com.example.DanceStudio.repository.DanceClassRepository;
import com.example.DanceStudio.service.DanceClassService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DanceClassServiceImpl implements DanceClassService {

    private final DanceClassRepository repository;

    public DanceClassServiceImpl(DanceClassRepository repository) {
        this.repository = repository;
    }

    @Override
    public DanceClassEntity create(DanceClassDTO dto) {
        DanceClassEntity d = new DanceClassEntity();
        d.setName(dto.getName());
        d.setStyle(dto.getStyle());
        d.setPrice(dto.getPrice());
        d.setDuration(dto.getDuration());
        return repository.save(d);
    }

    @Override
    public List<DanceClassEntity> getAll() {
        return repository.findAll();
    }

    @Override
    public DanceClassEntity getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public DanceClassEntity update(Long id, DanceClassDTO dto) {
        DanceClassEntity d = getById(id);
        d.setName(dto.getName());
        d.setStyle(dto.getStyle());
        d.setPrice(dto.getPrice());
        d.setDuration(dto.getDuration());
        return repository.save(d);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}

