public class Campo {
    private int victoriasEntrenador1;
    private int victoriasEntrenador2;
    private int poderEntrenador1;
    private int poderEntrenador2;

    public int getVictoriasEntrenador1() {
        return victoriasEntrenador1;
    }  
    public int getVictoriasEntrenador2() {
        return victoriasEntrenador2;
    } 
    public int getPoderEntrenador1() {
        return poderEntrenador1;
    }
    public int getPoderEntrenador2() {
        return poderEntrenador2;
    }
    public void setVictoriasEntrenador1(int entrenador) {
        this.victoriasEntrenador1 = 0;
    }
    public void setVictoriasEntrenador2(int entrenador) {
        this.victoriasEntrenador2 = 0;
    }

    public void habilidadesAplicadas(Entrenador entrenador1, Entrenador entrenador2, int ronda) {

            Pokemon pokeEntrenador1 = entrenador1.getPokemonRonda(ronda);
            Pokemon pokeEntrenador2 = entrenador2.getPokemonRonda(ronda);
            pokeEntrenador1.aplicarHabilidad();
            pokeEntrenador2.aplicarHabilidad();
            
    }

    public void batalla(Entrenador entrenador1, Entrenador entrenador2, int ronda) {
            Pokemon pokeEntrenador1 = entrenador1.getPokemonRonda(ronda);
            Pokemon pokeEntrenador2 = entrenador2.getPokemonRonda(ronda);
            int ataqueEntrenador1 = pokeEntrenador1.getAtaqueModificado() + pokeEntrenador1.calcularEfectividad(pokeEntrenador2);
            int ataqueEntrenador2 = pokeEntrenador2.getAtaqueModificado() + pokeEntrenador2.calcularEfectividad(pokeEntrenador1);
            int defensaEntrenador1 = pokeEntrenador1.getDefensaModificada() + pokeEntrenador1.calcularEfectividad(pokeEntrenador1);
            int defensaEntrenador2 = pokeEntrenador2.getDefensaModificada() + pokeEntrenador2.calcularEfectividad(pokeEntrenador2);

            poderEntrenador1 = (ataqueEntrenador1 + defensaEntrenador1) - (ataqueEntrenador2 + defensaEntrenador2);
            poderEntrenador2 = (ataqueEntrenador2 + defensaEntrenador2) - (ataqueEntrenador1 + defensaEntrenador1);
            if (poderEntrenador1 > poderEntrenador2) {
                victoriasEntrenador1++;
            } else if (poderEntrenador2 > poderEntrenador1) {
                victoriasEntrenador2++;
            }
    }
}
