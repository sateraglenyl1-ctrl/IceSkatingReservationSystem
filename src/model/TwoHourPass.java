package model;

public class TwoHourPass extends SkatingPass {
    
    public TwoHourPass() {
        super("2-Hour Pass", 300.00);
    }

    @Override
    public String getAccessDescription() {
        return "Unlimited skating access for 2hours.";
    }
}
