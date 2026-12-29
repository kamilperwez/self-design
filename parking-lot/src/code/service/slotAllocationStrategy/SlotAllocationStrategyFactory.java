package code.service.slotAllocationStrategy;

public class SlotAllocationStrategyFactory {
    public static SlotAllocationStrategy getSlotAllocationStrategy(SlotAllocationStrategies slotAllocationStrategies){
        return switch (slotAllocationStrategies){
            case LINEAR -> new LinearSlotAllocationStrategy();
            case NEAR_ENTRY_EXIT -> new NearEntryExitSlotAllocationStrategy();
        };
    }
}
