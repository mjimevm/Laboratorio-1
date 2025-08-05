import java.util.Random;

public class Habilidad {
    private String nombre;
    private int modAtaque;
    private int modDefensa;
    private int probabilidad;
    
    public Habilidad(String nombre, int modAtaque, int modDefensa, int probabilidad) {
        this.nombre = nombre;
        this.modAtaque = modAtaque;
        this.modDefensa = modDefensa;
        this.probabilidad = probabilidad;
    }
    public boolean activar() {
        Random rand = new Random();
        boolean activo = rand.nextInt(100) < probabilidad;
        return activo;
    }
    public String getNombre() { 
        return nombre; 
    }
    public int getModAtaque() { 
        return modAtaque;
    }
    public int getModDefensa() {
        return modDefensa; 
    }
    public int getProbabilidad() { 
        return probabilidad; 
    }
}
