package models;

public enum EntitySprite
{
    H("🐰"),
    P("🐺"),
    G("🌿"),
    R("🗿"),
    T("🌳");

    private final String symbol;
    EntitySprite(String symbol)
    {
        this.symbol = symbol;
    }
    @Override
    public String toString() {
        return symbol;
    }
}
