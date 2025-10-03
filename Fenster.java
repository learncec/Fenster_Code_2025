public class Fenster
{
    private String material;
    private int preis;
    private boolean kippbar;
    
    
    public Fenster(String material, int preis, boolean kippbar)
    {
        setMaterial(material);
        setPreis(preis);
        setKippbar(kippbar);
    }
    public Fenster(int preis)
    {
        setMaterial("Alu");
        setPreis(preis);
        setKippbar(true);        
    }
    public Fenster(String material, int preis)
    {
        setMaterial(material);
        setPreis(preis);
        setKippbar(true);
    }
    public Fenster()
    {
        setMaterial("Alu");
        setPreis(499);
        setKippbar(true);
    }
    
    
    public void setMaterial(String material)
    {
        this.material = material;
    }
    public void setPreis(int preis)
    {
        this.preis = preis;
    }
    public void setKippbar(boolean kippbar)
    {
        this.kippbar = kippbar;
    }
    
    public String getMaterial()
    {
        return material;
    }
    public int getPreis()
    {
        return preis;
    }
    public boolean getKippbar()
    {
        return kippbar;
    }
    
    //ifAbfrage, kippbar oder nicht kippbar
    public void printFenster()
    {
        if(kippbar == true )
        {
        System.out.println("Das Material des Fensters ist: " + material + ", der Preis dafür ist: " + preis + " und, ist es kippbar.");
        }
        else {
        System.out.println("Das Material des Fensters ist: " + material + ", der Preis dafür ist: " + preis + " und, ist nicht kippbar.");
        }
    }
}