package com.app.optimal_truck.service;

import com.app.optimal_truck.DTO.OrderDTO;
import com.app.optimal_truck.DTO.RequestDTO;
import com.app.optimal_truck.DTO.ResponseDTO;
import com.app.optimal_truck.DTO.TruckDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LoadOptimizerServiceImpl implements  LoadOptimizerService{
    @Override
    public ResponseDTO optimizeLoad(RequestDTO requestDTO) {

        TruckDTO truck = requestDTO.getTruck();
        List<OrderDTO> orders = requestDTO.getOrders();

        // Edge case: no orders
        if (orders == null || orders.isEmpty()) {
            return new ResponseDTO(
                    truck.getId(),
                    new ArrayList<>(),
                    0,
                    0,
                    0,
                    0.0,
                    0.0
            );
        }

        long maxWeight = truck.getMaxWeightLbs();
        long maxVolume = truck.getMaxVolumeCuft();

        int n = orders.size();

        long bestPayout = 0;
        long bestWeight = 0;
        long bestVolume = 0;
        List<String> bestOrderIds = new ArrayList<>();


        int totalSubsets = 1 << n;

        for (int mask = 0; mask < totalSubsets; mask++) {

            long totalWeight = 0;
            long totalVolume = 0;
            long totalPayout = 0;

            List<OrderDTO> selectedOrders = new ArrayList<>();
            List<String> selectedOrderIds = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {

                    OrderDTO order = orders.get(i);

                    totalWeight += order.getWeightLbs();
                    totalVolume += order.getVolumeCuft();
                    totalPayout += order.getPayoutCents();

                    if (totalWeight > maxWeight || totalVolume > maxVolume) {
                        break;
                    }

                    selectedOrders.add(order);
                    selectedOrderIds.add(order.getId());
                }
            }

            // Capacity check
            if (totalWeight > maxWeight || totalVolume > maxVolume) {
                continue;
            }

            // Compatibility checks
            if (!isRouteCompatible(selectedOrders)) continue;
            if (!isHazmatCompatible(selectedOrders)) continue;
            if (!isTimeCompatible(selectedOrders)) continue;

            // Max payout
            if (totalPayout > bestPayout) {
                bestPayout = totalPayout;
                bestWeight = totalWeight;
                bestVolume = totalVolume;
                bestOrderIds = selectedOrderIds;
            }
        }

        double utilizationWeight = (bestWeight * 100.0) / maxWeight;
        double utilizationVolume = (bestVolume * 100.0) / maxVolume;

        return new ResponseDTO(
                truck.getId(),
                bestOrderIds,
                bestPayout,
                bestWeight,
                bestVolume,
                round(utilizationWeight),
                round(utilizationVolume)
        );
    }


    private boolean isRouteCompatible(List<OrderDTO> selectedOrders) {
        if (selectedOrders.isEmpty()) return true;

        String origin = selectedOrders.get(0).getOrigin();
        String destination = selectedOrders.get(0).getDestination();

        for (OrderDTO order : selectedOrders) {
            if (!order.getOrigin().equalsIgnoreCase(origin) ||
                    !order.getDestination().equalsIgnoreCase(destination)) {
                return false;
            }
        }
        return true;
    }

    private boolean isHazmatCompatible(List<OrderDTO> selectedOrders) {
        if (selectedOrders.isEmpty()) return true;

        boolean firstHazmat = selectedOrders.get(0).getIsHazmat();

        for (OrderDTO order : selectedOrders) {
            if (order.getIsHazmat() != firstHazmat) {
                return false;
            }
        }
        return true;
    }

    private boolean isTimeCompatible(List<OrderDTO> selectedOrders) {
        if (selectedOrders.isEmpty()) return true;

        for (OrderDTO order : selectedOrders) {
            if (order.getPickupDate().isAfter(order.getDeliveryDate())) {
                return false;
            }
        }

        return true;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

}
