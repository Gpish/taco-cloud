package com.cloud_kitchen.taco_cloud.controllers;

import com.cloud_kitchen.taco_cloud.dtos.CreateTacoRequestDto;
import com.cloud_kitchen.taco_cloud.models.Taco;
import com.cloud_kitchen.taco_cloud.services.IDesignService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/design", produces = "application/json")
public class DesignRestController {

    private final IDesignService designService;

    public DesignRestController(IDesignService designService) {
        this.designService = designService;
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<Taco> createDesign(@Valid @RequestBody CreateTacoRequestDto createTacoRequestDto) {

        Taco taco = designService.processDesign(createTacoRequestDto, null);

        return new ResponseEntity<>(taco, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Taco> getTacoDesignById(@PathVariable("id") Long id) {
        Taco taco = designService.getTacoById(id);

        return new ResponseEntity<>(taco, HttpStatus.OK);
    }
}
