package sigils;

public class ManyLivesSigil implements SacrificeSigil
{
    @Override
    public boolean survivesSacrifice()
    {
        return true;
    }
}