package model;

public class UnlimitedPass extends SkatingPass {

    public UnlimitedPass() {
        super("Unlimited Skating Pass", 500.00);
    }

    @Override
    public String getAccessDescription() {
        return "Unlimited skating access during the selected 2-hour session.";
    }
}
