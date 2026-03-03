import java.util.Locale;
import java.util.Scanner;

public class OperatorLabInteractive {

    public static void main(String[] args) {

        Scanner Clavier = new Scanner(System.in);
        Clavier.useLocale(Locale.ENGLISH);

        System.out.println("Choisir un type: int | double | float | long");
        String type = Clavier.nextLine();

        switch (type) {

            case "int":
                System.out.print("Entrer premier entier: ");
                int entier1 = Clavier.nextInt();

                System.out.print("Entrer second entier: ");
                int entier2 = Clavier.nextInt();

                System.out.print("Choisir operation (+ - * / %): ");
                char optionInt = Clavier.next().charAt(0);

                switch (optionInt) {
                    case '+':
                        System.out.println("Resultat: " + (entier1 + entier2));
                        break;
                    case '-':
                        System.out.println("Resultat: " + (entier1 - entier2));
                        break;
                    case '*':
                        System.out.println("Resultat: " + (entier1 * entier2));
                        break;
                    case '/':
                        System.out.println("Resultat: " + (entier1 / entier2));
                        System.out.println("⚠ Division entière si b ≠ 0");
                        break;
                    case '%':
                        System.out.println("Resultat: " + (entier1 % entier2));
                        break;
                    default:
                        System.out.println("Operation invalide");
                }
                break;

            case "double":
                System.out.print("Entrer premier double: ");
                double double1 = Clavier.nextDouble();

                System.out.print("Entrer second double: ");
                double double2 = Clavier.nextDouble();

                System.out.print("Choisir operation (+ - * /): ");
                char optionDouble = Clavier.next().charAt(0);

                switch (optionDouble) {
                    case '+':
                        System.out.println("Resultat: " + (double1 + double2));
                        break;
                    case '-':
                        System.out.println("Resultat: " + (double1 - double2));
                        break;
                    case '*':
                        System.out.println("Resultat: " + (double1 * double2));
                        break;
                    case '/':
                        System.out.println("Resultat: " + (double1 / double2));
                        break;
                    default:
                        System.out.println("Operation invalide");
                }
                break;

            case "float":
                System.out.print("Entrer premier float: ");
                float float1 = Clavier.nextFloat();

                System.out.print("Entrer second float: ");
                float float2 = Clavier.nextFloat();

                System.out.println("Resultat addition: " + (float1 + float2));
                break;

            case "long":
                System.out.print("Entrer premier long: ");
                long long1 = Clavier.nextLong();

                System.out.print("Entrer second long: ");
                long long2 = Clavier.nextLong();

                System.out.println("Resultat addition: " + (long1 + long2));
                break;

            default:
                System.out.println("type non définis");
        }


    }
}