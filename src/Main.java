import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String senha = "";
        String Ssecreta= "desenvolvedor";
        System.out.println("Adivinhe a senha secreta...");
        senha = scanner.nextLine();
        while(!senha.equals(Ssecreta)){
            System.out.println("Senha incorreta, tente novamente:");
            senha = scanner.nextLine();
        }
        System.out.println("Você acertou a senha!!");
    }
}
