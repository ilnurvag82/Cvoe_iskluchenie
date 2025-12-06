import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String input = scan.nextLine();
        try{
            CharInvalid.validateCharacters(input);
        }
        catch(CharInvalid e){
            System.out.println(e.getMessage());
        }
    }
}