package com.app.optimal_truck.service;


import com.app.optimal_truck.DTO.OrderDTO;
import com.app.optimal_truck.DTO.RequestDTO;
import com.app.optimal_truck.DTO.ResponseDTO;
import com.app.optimal_truck.DTO.TruckDTO;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoadOptimizerPerformanceTest {

    private final LoadOptimizerService service = new LoadOptimizerServiceImpl();

    @Test
    void performanceTest_nEquals22_shouldRunUnder800ms() {

        TruckDTO truck = new TruckDTO();
        truck.setId("truck-perf");
        truck.setMaxWeightLbs(44000);
        truck.setMaxVolumeCuft(3000);

        List<OrderDTO> orders = new ArrayList<>();

        for (int i = 0; i < 22; i++) {
            OrderDTO order = new OrderDTO();
            order.setId("ord-" + i);
            order.setPayoutCents(200000 + (i * 1000));
            order.setWeightLbs(1000 + (i * 100));
            order.setVolumeCuft(100 + (i * 10));
            order.setOrigin("Los Angeles, CA");
            order.setDestination("Dallas, TX");
            order.setPickupDate(LocalDate.of(2025, 12, 1));
            order.setDeliveryDate(LocalDate.of(2025, 12, 10));
            order.setIsHazmat(false);

            orders.add(order);
        }

        RequestDTO request = new RequestDTO();
        request.setTruck(truck);
        request.setOrders(orders);


        service.optimizeLoad(request);

        int runs = 5;
        long totalTime = 0;

        for (int i = 0; i < runs; i++) {
            long start = System.nanoTime();
            ResponseDTO response = service.optimizeLoad(request);
            long end = System.nanoTime();
            totalTime += (end - start);
        }

        long avgMs = (totalTime / runs) / 1_000_000;

        System.out.println("Average execution time (ms): " + avgMs);

        assertTrue(avgMs < 800, "Performance test failed! avgMs=" + avgMs);
    }
}
