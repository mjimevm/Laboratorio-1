import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Pokemon [] pokemones = new Pokemon[8];

        pokemones[0] = new Pokemon("Pikachu", "Eléctrico", 50, 40, new Habilidad("Trueno", 10, 0, 30));
        pokemones[1] = new Pokemon("Charmander", "Fuego", 55, 35, new Habilidad("Llama Final", 15, 0, 30));
        pokemones[2] = new Pokemon("Squirtle", "Agua", 48, 50, new Habilidad("Chorro Agua", 12, 0, 25));
        pokemones[3] = new Pokemon("Bulbasaur", "Planta", 45, 40, new Habilidad("Hoja Afilada", 10, 0, 35));
        pokemones[4] = new Pokemon("Pidgey", "Agua", 40, 30, new Habilidad("Tsunami", 8, 0, 40));
        pokemones[5] = new Pokemon("Jolteon", "Eléctrico", 52, 42, new Habilidad("Rayo", 14, 0, 20));
        pokemones[6] = new Pokemon("Vulpix", "Fuego", 48, 37, new Habilidad("Llamas Infernales", 10, 0, 25));
        pokemones[7] = new Pokemon("Oddish", "Planta", 43, 45, new Habilidad("Esporas", 9, 3, 30));
        
        System.out.println("--- BATALLA POKÉMON ---");
        
        Entrenador entrenador1 = new Entrenador("Entrenador 1");
        Entrenador entrenador2 = new Entrenador("Entrenador 2");
        
        seleccionarEquipo(entrenador1, pokemones);
        seleccionarEquipo(entrenador2, pokemones);
        Campo campo = new Campo();
        System.out.println("\n--- COMIENZA LA BATALLA ENTRE " + entrenador1.getNombre().toUpperCase() + " Y " + entrenador2.getNombre().toUpperCase() + " ---");

        for (int ronda = 1; ronda <= 4; ronda++) {

            System.out.println("\nRONDA " + ronda + ":");

            Pokemon pokeEntrenador1 = entrenador1.getPokemonRonda(ronda);
            Pokemon pokeEntrenador2 = entrenador2.getPokemonRonda(ronda);

            System.out.println(pokeEntrenador1.getNombre() + " vs " + pokeEntrenador2.getNombre());

            campo.habilidadesAplicadas(entrenador1, entrenador2, ronda);
            campo.batalla(entrenador1, entrenador2, ronda);
            if (pokeEntrenador1.getHabilidadActiva()) {
                System.out.println("\n" + pokeEntrenador1.getNombre() + " usó " + pokeEntrenador1.getHabilidad() + "!");
            } else {
                System.out.println("\n" + pokeEntrenador1.getNombre() + " no pudo activar su habilidad."); 
            }
            if (pokeEntrenador2.getHabilidadActiva()) {
                System.out.println(pokeEntrenador2.getNombre() + " usó " + pokeEntrenador2.getHabilidad() + "!");
            } else {
                System.out.println(pokeEntrenador2.getNombre() + " no pudo activar su habilidad.");
            }
            System.out.println("\nPoder de " + entrenador1.getNombre() + ": " + campo.getPoderEntrenador1());
            System.out.println("Poder de " + entrenador2.getNombre() + ": " + campo.getPoderEntrenador2());

            if (campo.getPoderEntrenador1() > campo.getPoderEntrenador2()) {
                System.out.println("\n" + entrenador1.getNombre() + " ganó la ronda!");
                campo.getVictoriasEntrenador1();
            } else if (campo.getPoderEntrenador2() > campo.getPoderEntrenador1()) {
                System.out.println("\n" + entrenador2.getNombre() + " ganó la ronda!");
                campo.getVictoriasEntrenador2();
            } else {
                System.out.println("¡EMPATE!");
            }
        }
            System.out.println("\n--- RESULTADO FINAL ---");
            System.out.println(entrenador1.getNombre() + ": " + campo.getVictoriasEntrenador1() + " victorias");
            System.out.println(entrenador2.getNombre() + ": " + campo.getVictoriasEntrenador2() + " victorias");
        
            if (campo.getVictoriasEntrenador1() > campo.getVictoriasEntrenador2()) {
                System.out.println("¡" + entrenador1.getNombre().toUpperCase() + " GANÓ!");
            } else if (campo.getVictoriasEntrenador2() > campo.getVictoriasEntrenador1()) {
                System.out.println("¡" + entrenador2.getNombre().toUpperCase() + " GANÓ!");
            } else {
                System.out.println("¡HA SIDO UN EMPATE!");
            }
        }
    
    
    public static void seleccionarEquipo(Entrenador entrenador, Pokemon ... pokemones) {
        Scanner teclado = new Scanner(System.in);
        System.out.println(entrenador.getNombre() + ", selecciona 4 Pokémon:");
        System.out.print("1. ");
        if (pokemones[0].getDisponible()) {
            System.out.println(pokemones[0].getNombre());
        } else {
            System.out.println("(Ya seleccionado)");
        }
        System.out.print("2. ");
        if (pokemones[1].getDisponible()) {
            System.out.println(pokemones[1].getNombre());
        } else {
            System.out.println("(Ya seleccionado)");
        }
        System.out.print("3. ");
        if (pokemones[2].getDisponible()) {
            System.out.println(pokemones[2].getNombre());
        } else {
            System.out.println("(Ya seleccionado)");
        }
        System.out.print("4. ");
        if (pokemones[3].getDisponible()) {
            System.out.println(pokemones[3].getNombre());
        } else {
            System.out.println("(Ya seleccionado)");
        }
        System.out.print("5. ");
        if (pokemones[4].getDisponible()) {
            System.out.println(pokemones[4].getNombre());
        } else {
            System.out.println("(Ya seleccionado)");
        }
        System.out.print("6. ");
        if (pokemones[5].getDisponible()) {
            System.out.println(pokemones[5].getNombre());
        } else {
            System.out.println("(Ya seleccionado)");
        }
        System.out.print("7. ");
        if (pokemones[6].getDisponible()) {
            System.out.println(pokemones[6].getNombre());
        } else {
            System.out.println("(Ya seleccionado)");
        }
        System.out.print("8. ");
        if (pokemones[7].getDisponible()) {
            System.out.println(pokemones[7].getNombre());
        } else {
            System.out.println("(Ya seleccionado)");
        }
        for(int i = 1; i <= 4; i++) {
            System.out.print("Elige Pokémon " + i + ": ");
            int opcion = teclado.nextInt();
            
            switch (opcion) {
                case 1: 
                    if (pokemones[0].getDisponible()) { 
                        entrenador.asignarPokemon(i, pokemones[0]); 
                        pokemones[0].setDisponible(false); 
                    } 
                    else if (pokemones[0].getDisponible() == false) {
                        System.out.println("Pokémon ya seleccionado, elige otro.");
                        i--;
                    }
                    break;
                case 2: 
                    if (pokemones[1].getDisponible()) { 
                        entrenador.asignarPokemon(i, pokemones[1]); 
                        pokemones[1].setDisponible(false); 
                    } 
                    else if (pokemones[1].getDisponible() == false) {
                        System.out.println("Pokémon ya seleccionado, elige otro.");
                        i--;
                    }
                    break;
                case 3: 
                    if (pokemones[2].getDisponible()) { 
                        entrenador.asignarPokemon(i, pokemones[2]); 
                        pokemones[2].setDisponible(false); 
                    } 
                    else if (pokemones[2].getDisponible() == false) {
                        System.out.println("Pokémon ya seleccionado, elige otro."); 
                        i--;
                    }
                    break;
                case 4: 
                    if (pokemones[3].getDisponible()) { 
                        entrenador.asignarPokemon(i, pokemones[3]); 
                        pokemones[3].setDisponible(false); 
                    } 
                    else if (pokemones[3].getDisponible() == false) {
                        System.out.println("Pokémon ya seleccionado, elige otro.");
                        i--;
                    }
                    break;
                case 5: 
                    if (pokemones[4].getDisponible()) { 
                        entrenador.asignarPokemon(i, pokemones[4]); 
                        pokemones[4].setDisponible(false); 
                    } 
                    else if (pokemones[4].getDisponible() == false) {
                        System.out.println("Pokémon ya seleccionado, elige otro.");
                        i--;
                    }
                    break;
                case 6: 
                    if (pokemones[5].getDisponible()) { 
                        entrenador.asignarPokemon(i, pokemones[5]); 
                        pokemones[5].setDisponible(false); 
                    } 
                    else if (pokemones[5].getDisponible() == false) {
                        System.out.println("Pokémon ya seleccionado, elige otro.");
                        i--;
                    }
                    break;
                case 7: 
                    if (pokemones[6].getDisponible()) { 
                        entrenador.asignarPokemon(i, pokemones[6]); 
                        pokemones[6].setDisponible(false);
                    } 
                    else if (pokemones[6].getDisponible() == false) {
                        System.out.println("Pokémon ya seleccionado, elige otro.");
                        i--;
                    }
                    break;
                case 8: 
                    if (pokemones[7].getDisponible()) { 
                        entrenador.asignarPokemon(i, pokemones[7]); 
                        pokemones[7].setDisponible(false); 
                    } 
                    else if (pokemones[7].getDisponible() == false) {
                        System.out.println("Pokémon ya seleccionado, elige otro."); 
                        i--;
                    }
                    break;
                default: 
                    System.out.println("Opción inválida"); 
                    i--;
            }
        }
    }
}