
public class Pokemon {
    private String nombre;
    private String tipo;
    private int ataque;
    private int defensa;
    private boolean disponible = true;
    private Habilidad habilidad;
    private int ataqueModificado;
    private int defensaModificada;

    public Pokemon(String nombre, String tipo, int ataque, int defensa, Habilidad habilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.habilidad = habilidad;
    }
    
    public void aplicarHabilidad() {
        if (habilidad.activar()) {
            ataqueModificado = ataque + habilidad.getModAtaque();
            defensaModificada = defensa + habilidad.getModDefensa();
        } else {
            ataqueModificado = ataque;
            defensaModificada = defensa;
        }
    }
    
    public int calcularEfectividad(Pokemon oponente) {
        String tipoOponente = oponente.getTipo();
        if ((tipo.equals("Fuego") && tipoOponente.equals("Planta")) ||(tipo.equals("Planta") && tipoOponente.equals("Agua")) ||(tipo.equals("Agua") && tipoOponente.equals("Fuego")) || (tipo.equals("Eléctrico") && tipoOponente.equals("Agua"))) {
            return 20;
        } else if((tipo.equals("Fuego") && tipoOponente.equals("Agua")) || (tipo.equals("Agua") && tipoOponente.equals("Planta")) || (tipo.equals("Planta") && tipoOponente.equals("Fuego"))) {
            return -10;
        }
        return 0;
    }
    public String getNombre() { 
        return nombre; 
    }
    public boolean getHabilidadActiva() { 
        return habilidad.activar(); 
    }
    public String getHabilidad() { 
        return habilidad.getNombre(); 
    }
    public String getTipo() { 
        return tipo; 
    }
    public boolean getDisponible() { 
        return disponible; 
    }
    public void setDisponible(boolean disponible) { 
        this.disponible = disponible; 
    }
    public int getAtaqueModificado() { 
        return ataqueModificado; 
    }
    public int getDefensaModificada() { 
        return defensaModificada; 
    }   
}
