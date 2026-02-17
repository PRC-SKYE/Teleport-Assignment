package com.app.optimal_truck.service;

import com.app.optimal_truck.DTO.RequestDTO;
import com.app.optimal_truck.DTO.ResponseDTO;

public interface LoadOptimizerService {
    ResponseDTO optimizeLoad(RequestDTO requestDTO);

}
