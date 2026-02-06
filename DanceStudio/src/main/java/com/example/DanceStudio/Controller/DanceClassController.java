package com.example.DanceStudio.Controller;


import com.example.DanceStudio.model.dto.DanceClassDTO;
import com.example.DanceStudio.model.entity.DanceClassEntity;
import com.example.DanceStudio.service.DanceClassService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/dance")
public class DanceClassController {

    private final DanceClassService service;

    public DanceClassController(DanceClassService service) {
        this.service = service;
    }

    @PostMapping
    public DanceClassEntity create(@RequestBody DanceClassDTO dto){
        return service.create(dto);
    }

    @GetMapping
    public List<DanceClassEntity> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public DanceClassEntity getById(@PathVariable Long id){
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public DanceClassEntity update(@PathVariable Long id,
                             @RequestBody DanceClassDTO dto){
        return service.update(id,dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}

