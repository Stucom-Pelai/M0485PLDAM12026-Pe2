
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 * 7962345
 *
 * @author Usuario
 */
public class pokedex {

    static ArrayList<String> pokemon = new ArrayList<>();
    static int ultimoPokemon = 0;
    static Scanner scanner = new Scanner(System.in);
    static String[] StarterPack = new String[7];
    static int[] StarterPackFreePlaces = new int[7];
    
    //static String[] pokemon = new String[151];

    public static int menu() {
        System.out.println("1 - Fill Pokedex auto");
        System.out.println("2 - Add Pokemon");
        System.out.println("3 - Add Pokemon at position");
        System.out.println("4 - Delete pokemon");
        System.out.println("5 - Delete Pokemon at Position");
        System.out.println("6 - Find Pokemon");
        System.out.println("7 - Show All Pokemon");
        System.out.println("8 - Get Pokemon at Position");
        System.out.println("9 - Count Pokemon");
        System.out.println("10 - Hack Pokedex");
        System.out.println("11 - Erase Pokedex info");
        System.out.println("12 - Exit");
        return scanner.nextInt();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        StarterPack[0] = "pikachu"; StarterPack[1] ="Shedinja"; StarterPack[2] = "Exeggutor"; StarterPack[3] = "Incineroar"; StarterPack[4] = "Xerneas"; StarterPack[5] ="Reshiram";
        int onc;
        boolean loop = true;
        while (loop) {
            onc = menu();
            switch (onc) {
                case 7:
                    mostrarPokemons();
                    break;
                case 9:
                    contarPokemons();
                    break;
                case 6:
                    findPokemon();
                    break;
                case 2:
                    addPokemon();
                    break;
                case 3:
                    addPokemonWithPosition();
                    break;
                case 4:
                    delitePokemon();
                    break;
                case 5:
                    delitePokemonWithPosition();
                    break;
                case 1:
                    addStartPackPokemons();
                    break;
                case 8:
                    BuscarPokemonPorPosicion();
                    break;
                case 11:
                    erase();
                    break;
                case 10:
                    HackPokedex();
                    break;
                case 12:
                    loop = false;
                    break;
            }
        }
    }
    public static void HackPokedex(){
        int ultimoPokemon = pokemon.size();
        pokemon.clear();
        if (ultimoPokemon > 100){
            for (int i = 0; i < ultimoPokemon; i++){
                pokemon.add("ditto");
            }    
        }
        else{
            for (int i = 0; i < 100; i++){
                pokemon.add("ditto");
            }
        }
        ultimoPokemon = pokemon.size();
        System.out.println("Now all pokemons until position " + ultimoPokemon + " are ditto!");
    }
    public static void erase(){
        System.out.println("Pokedex is empty");
        pokemon.clear();
    }
    public static void BuscarPokemonPorPosicion(){
        System.out.println("Type position you want to find: ");
        int answer2 = scanner.nextInt();
        if (answer2 > pokemon.size()){
            System.out.println("This place is already empty");
            return;
        }
        if (pokemon.get(answer2-1).equals("")){
            System.out.println("This place is already empty");
            return;
        }
        System.out.println("In position " + answer2 + " theres " + pokemon.get(answer2-1) + " pokemon");
    }
    public static void delitePokemonWithPosition(){
        System.out.println("Type the position you want to delite");
        int answer2 = scanner.nextInt();
        if (answer2 > pokemon.size()){
            System.out.println("This place is already empty, is out of the pokedex full space");
            return;
        }
        if (pokemon.get(answer2-1).equals("")){
            System.out.println("This place is already empty");
            return;
        }
        System.out.println("pokemon " + pokemon.get(answer2-1) + " from position " + answer2 + " is delited");
        pokemon.remove(answer2-1);
    }
    public static void delitePokemon(){
        ultimoPokemon = pokemon.size();
        if (ultimoPokemon == 0){
            return;
        }
        System.out.println("The last pokemon "+pokemon.getLast()+" in position "+ultimoPokemon+" is delited");
        pokemon.removeLast();  
    }
    public static void addStartPackPokemons(){
        ultimoPokemon = pokemon.size();
        boolean Continuation = true;
        for (int i = 0; i < ultimoPokemon; i++){
            if (pokemon.get(i).equals("pikachu") || pokemon.get(i).equals("Shedinja") || pokemon.get(i).equals("Exeggutor") || pokemon.get(i).equals("Incineroar") || pokemon.get(i).equals("Xerneas") || pokemon.get(i).equals("Reshiram")){
                System.out.println("Theres pokemon that already is in your pokedex");
                return;
            }
        }
        for (int i2 = 0; i2<6; i2++){
            if(Continuation){
                for (int i = 0; i < ultimoPokemon; i++){

                    if(pokemon.get(i).equals("")){
                        pokemon.set(i, StarterPack[i2]);
                        i2++;
                    }
                }
                Continuation = false;
            }
        pokemon.add(StarterPack[i2]);
        }
        
        System.out.println("Starter pack is already in your pokedex!");  
    }
    public static void addPokemonWithPosition(){
        ultimoPokemon = pokemon.size();
        System.out.println("What pokemon you want to add?");
        String answer = scanner.next();
        System.out.println("In what position?");
        int answer2 = scanner.nextInt();
        if(answer2 < ultimoPokemon){
            for (int i = 0; i< ultimoPokemon;i++){
                if (answer.equals(pokemon.get(i))){
                    System.out.println("This pokemon is already in pokedex");
                    return;
                }
            }
            if (pokemon.get(answer2-1).equals("")){
                pokemon.set(answer2-1, answer);
                System.out.println("Pokemon "+answer+" was added in position " + answer2);
            }
            else{
                System.out.println("This position is not empty");
            }
        }
        else{
            for(int i = 0; i < (answer2-ultimoPokemon); i++){
                pokemon.add("");
            }
            pokemon.set(answer2-ultimoPokemon, answer);
            System.out.println("Pokemon "+answer+" was added in position " + answer2);
        }
    }
    public static void addPokemon(){
        System.out.println("What pokemon you want to add?");
        String answer = scanner.next();
        ultimoPokemon = pokemon.size();
        int PrimeraPlaza = -1;
        for (int i = 0; i< ultimoPokemon;i++){
                if (answer.equals(pokemon.get(i))){
                    System.out.println("This pokemon is already in pokedex");
                    return;
                }
            }
        for (int i = 0; i<ultimoPokemon;i++){
            if (pokemon.get(i).equals("")){
                PrimeraPlaza = i;
                break;
            }
        }
        if (PrimeraPlaza == -1){
            pokemon.add(answer);
        }
        else{
        pokemon.set(PrimeraPlaza, answer);
        }
        System.out.println("Your pokemon " +answer+" was added in position " + (ultimoPokemon+1));
    }
    public static void findPokemon(){
        System.out.println("What's the pokemon are you searching for?");
        String answer = scanner.next();
        ultimoPokemon = pokemon.size();
        for (int i = 0; i<ultimoPokemon;i++){
            if (pokemon.get(i).equals(answer)){
                System.out.println("Your pokemon "+answer+" is located in the position "+(i+1));
                return;
            }
        }
        System.out.println("theres no pokemon with that name.");
    }
    public static void contarPokemons(){
        int cantitad = 0;
        ultimoPokemon = pokemon.size();
        for (int i = 0; i<ultimoPokemon;i++){
            if (!pokemon.get(i).equals("")){
                cantitad++;
            }
        }
        System.out.println(cantitad);
    }
    public static void mostrarPokemons(){
        ultimoPokemon = pokemon.size();
        String text = "Yours pokemons are: ";
        for (int i = 0; i < ultimoPokemon; i++){
            if (pokemon.get(i).equals("")){
                text += "";
            }
            else{
                text += (pokemon.get(i) + " in position " + (i+1)+ ", ");
            }
        }
        if (ultimoPokemon == 0){
            System.out.println("Your pokedex is empty");
        }
        else{
            System.out.println(text);
        }
    }
//    public static int ultimaPlaza(){
//        int ultimo = 0;
//        for (int i = 0; i<150;i++){
//            if(!pokemon.get(i).equals("")){
//                
//                ultimo = i;
//            }
//        }
//        return ultimo+1;
//    }
//}
}