import java.util.Scanner;

public class TextUI {
    private Scanner scanner;
    private SimpleDictionary simpleDictionary;

    public TextUI(Scanner scanner, SimpleDictionary simpleDictionary){
        this.scanner = scanner;
        this.simpleDictionary = simpleDictionary;
    }

    public void start(){

        while(true){
            System.out.print("Command: ");
            String answer = scanner.nextLine();

            if (answer.equals("end")){
                break;

            } else if (answer.equals("add")){

                System.out.print("Word: ");
                String word = scanner.nextLine();
                System.out.print("Translation: ");
                String translation = scanner.nextLine();
                
                this.simpleDictionary.add(word, translation);

            } else if (answer.equals("search")){

                System.out.print("To be translated: ");
                String translated = scanner.nextLine();
                String translation = this.simpleDictionary.translate(translated);

                if (translation == null){
                    System.out.println("Word " + translated + " was not found");

                } else {
                    System.out.println("Translation: " + translation);

                }
            }
            else {
                System.out.println("Unknown command");
            }
        }
        System.out.println("Bye bye!");
    }
    

}
