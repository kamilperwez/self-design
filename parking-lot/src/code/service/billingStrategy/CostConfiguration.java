package code.service.billingStrategy;

import code.model.constants.VehicleType;

import java.util.HashMap;

public class CostConfiguration {
    static HashMap<VehicleType, Integer> initialHourCostMap;
    static HashMap<VehicleType, Integer> additionalHourCostMap;
    static final double surgeFactor=1.678;

    static{
        initialHourCostMap=new HashMap<>();
        initialHourCostMap.put(VehicleType.TWO_WHEELER,40);
        initialHourCostMap.put(VehicleType.FOUR_WHEELER,80);

        additionalHourCostMap=new HashMap<>();
        additionalHourCostMap.put(VehicleType.TWO_WHEELER,20);
        additionalHourCostMap.put(VehicleType.FOUR_WHEELER,40);
    }

}
