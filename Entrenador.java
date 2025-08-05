public class Entrenador {
    private String nombre;
    private Pokemon poke1;
    private Pokemon poke2;
    private Pokemon poke3;
    private Pokemon poke4;

    public Entrenador(String nombre) {
        this.nombre = nombre;
    }
    public void asignarPokemon(int opcion, Pokemon pokemon) {
        switch (opcion) {
            case 1:
                poke1 = pokemon;
                break;
            case 2:
                poke2 = pokemon;
                break;
            case 3:
                poke3 = pokemon;
                break;
            case 4:
                poke4 = pokemon;
                break;
        }
    }
    public Pokemon getPokemonRonda(int ronda) {
        switch (ronda) {
            case 1:
                return poke1;
            case 2:
                return poke2;
            case 3:
                return poke3;
            case 4:
                return poke4;
            default:
                return null;
        }
    }   
    public String getNombre() {
        return nombre;
    }
}
