
public class UnlimitedPass extends SkatingPass {

    public UnlimitedPass() {
        super("Unlimited Day Pass", 500.00);
    }

    @Override
    public String getAccessDescription() {
        return "Unlimited skating access throughout the operating day.";
    }
}
