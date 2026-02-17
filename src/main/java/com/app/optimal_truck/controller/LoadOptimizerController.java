package com.app.optimal_truck.controller;

import com.app.optimal_truck.DTO.RequestDTO;
import com.app.optimal_truck.DTO.ResponseDTO;
import com.app.optimal_truck.service.LoadOptimizerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/load-optimizer")
public class LoadOptimizerController {
    private final LoadOptimizerService loadOptimizerService;


    @PostMapping("/optimize")
    public ResponseEntity<ResponseDTO> optimizeLoad(
            @Valid @RequestBody RequestDTO requestDTO) {

        ResponseDTO response = loadOptimizerService.optimizeLoad(requestDTO);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
