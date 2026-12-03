
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**7962345
 *
 * @author Usuario
 */
public class pokedex2_nuevo {
    
    static int ultimoPokemon = 0;
    static Scanner scanner = new Scanner(System.in);
    static String[] pokemon = new String[151];
    
    public static int menu(){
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
        System.out.println("12 - Info");
        return scanner.nextInt();
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        for (int i = 0; i<150;i++){
            pokemon[i] = "";
        }
        pokemon[0] = "pikachu";pokemon[1]="Shedinja";pokemon[2]="Exeggutor";pokemon[3]="Incineroar";pokemon[4]="Xerneas";pokemon[5]="Reshiram";
        int onc;
        boolean loop = true;
        while(loop){
            onc = menu();
            switch(onc){
                case 7:mostrarPokemons();break;
                case 9:contarPokemons();break;
                case 6: findPokemon(); break;
                case 2:addPokemon(); break;
                case 3:addPokemonWithPosition();break;
                case 4: delitePokemon();break;
                case 5: delitePokemonWithPosition();break;
                case 1:addStartPackPokemons();break;
                case 8: BuscarPokemonPorPosicion();break;
                case 11: erase();break;
                case 10: HackPokedex();break;
                case 12: loop = false; break;
            }
        }
    }
    public static void HackPokedex(){
        ultimoPokemon = ultimaPlaza();
        if (ultimoPokemon > 100){
            for (int i = 0; i < ultimoPokemon; i++){
                pokemon[i] = "ditto";
            }    
        }
        else{
            for (int i = 0; i < 101; i++){
                pokemon[i] = "ditto";
            }
        }
        ultimoPokemon = ultimaPlaza();
        System.out.println("Now all pokemons until position " + ultimoPokemon + " are ditto!");
    }
    public static void erase(){
        for (int i = 0; i<150;i++){
            pokemon[i] = "";
        }
        System.out.println("Pokedex is empty");
    }
    public static void BuscarPokemonPorPosicion(){
        System.out.println("Type position you want to find: ");
        int answer2 = scanner.nextInt();
        if (!pokemon[answer2-1].equals("")){
            System.out.println("This place is already empty");
            return;
        }
        System.out.println("In position " + answer2 + " theres " + pokemon[answer2-1] + " pokemon");
    }
    public static void delitePokemonWithPosition(){
        System.out.println("Type the position you want to delite");
        int answer2 = scanner.nextInt();
        if (!pokemon[answer2-1].equals("")){
            System.out.println("This place is already empty");
            return;
        }
        System.out.println("pokemon " + pokemon[answer2-1] + " from position " + answer2 + " is delited");
    }
    public static void delitePokemon(){
        ultimoPokemon = ultimaPlaza();
        if (ultimoPokemon == 0){
            return;
        }
        System.out.println("The last pokemon "+pokemon[ultimoPokemon-1]+" in position "+ultimoPokemon+" is delited");
        pokemon[ultimoPokemon-1] = "";
    }
    public static void addStartPackPokemons(){
        ultimoPokemon = ultimaPlaza();
        if (ultimoPokemon > 145){
            System.out.println("In your pokedex theres no enought space for autofill");
            return;
        }
        for (int i = 0; i < ultimoPokemon; i++){
            if (pokemon[i].equals("pikachu") || pokemon[i].equals("Shedinja") || pokemon[i].equals("Exeggutor") || pokemon[i].equals("Incineroar") || pokemon[i].equals("Xerneas") || pokemon[i].equals("Reshiram")){
                System.out.println("Theres pokemon that already is in your pokedex");
                return;
            }
        }
        pokemon[ultimoPokemon] = "pikachu";pokemon[ultimoPokemon+1]="Shedinja";pokemon[ultimoPokemon+2]="Exeggutor";pokemon[ultimoPokemon+3]="Incineroar";pokemon[ultimoPokemon+4]="Xerneas";pokemon[ultimoPokemon+5]="Reshiram";
    }
    public static void addPokemonWithPosition(){
        System.out.println("What pokemon you want to add?");
        String answer = scanner.next();
        System.out.println("In what position?");
        int answer2 = scanner.nextInt();
        if (pokemon[answer2-1].equals("")){
            pokemon[answer2-1] = answer;
            System.out.println("Pokemon "+answer+" was added in position " + answer2);
        }
        else{
            System.out.println("This position is not empty");
        }
    }
    public static void addPokemon(){
        System.out.println("What pokemon you want to add?");
        String answer = scanner.next();
        ultimoPokemon = ultimaPlaza();
        int PrimeraPlaza = 0;
        
        for (int i = 0; i<ultimoPokemon+1;i++){
            if (pokemon[i].equals("")){
                PrimeraPlaza = i;
                break;
            }
            if (i == 150){
                System.out.println("Theres no space in your pokedex");
                return;
            }
        }
        pokemon[PrimeraPlaza] = answer;
        System.out.println("Your pokemon " +answer+" was added in position " + (PrimeraPlaza+1));
    }
    public static void findPokemon(){
        System.out.println("What's the pokemon are you searching for?");
        String answer = scanner.nextLine();
        ultimoPokemon = ultimaPlaza();
        for (int i = 0; i<ultimoPokemon;i++){
            if (pokemon[i].equals(answer)){
                System.out.println("Your pokemon "+answer+" is located in the position "+(i+1));
                break;
            }
        }
    }
    public static void contarPokemons(){
        int cantitad = 0;
        ultimoPokemon = ultimaPlaza();
        for (int i = 0; i<ultimoPokemon;i++){
            if (!pokemon[i].equals("")){
                cantitad++;
            }
        }
        System.out.println(cantitad);
    }
    public static void mostrarPokemons(){
        ultimoPokemon = ultimaPlaza();
        String text = "Yours pokemons are: ";
        for (int i = 0; i < ultimoPokemon; i++){
            if (pokemon[i].equals("")){
                text += "";
            }
            else{
                text += (pokemon[i] + " in position " + (i+1)+ ", ");
            }
        }
        
        for (int i = 0; i<ultimoPokemon;i++){
            int i2 = 0;
            if (pokemon[i].equals("")){
                i2 += 1;
            }
            if(i == ultimoPokemon-1){
            if (i2 == ultimoPokemon){
                System.out.println("Your pokedex is empty");
            }
            else{
                System.out.println(text);
            }
            }
        }
    }
    public static int ultimaPlaza(){
        int ultimo = 0;
        for (int i = 0; i<150;i++){
            if(!pokemon[i].equals("")){
                
                ultimo = i;
            }
        }
        return ultimo+1;
    }
}