package code.service.billingStrategy;

public class BillCalculationStrategyFactory {
    public static BillCalculationStrategy getBillCalculationStrategy(BillCalculationStrategies billCalculationStrategies){
        return switch(billCalculationStrategies){
            case SIMPLE -> SimpleBillCalculationStrategy.getInstance();
            case SURGE -> SurgeBillCalculationStrategy.getInstance();
        };
    }
}
