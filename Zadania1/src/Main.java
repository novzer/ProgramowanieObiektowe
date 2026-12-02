//    Zad.1
//    System.out.println("Ania");
//    System.out.println("Bartek");
//    System.out.println("Kasia");
//    Zad.2
//    String imie = "Bartek";
//    int rokUrodzenia = 2009;
//    double liczba = 0.66;
//    Zad.3
//    System.out.println("Mam na imię " + imie + " mam " + (2026 - rokUrodzenia) + " lat" + " i będę pisać maturę za " + liczba + " roku");
//    Zad.4
//import java.util.Scanner;
//
//class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        double stopnie;
//
//        System.out.print("Podaj temperature na dworze w stopniach Celsjusza: ");
//        stopnie = scanner.nextDouble();
//
//        double fahrenheit = 1.8 * stopnie + 32.0;
//
//        System.out.println("Temperatura w skali Fahrenheita: " + fahrenheit + " F");
//    }
//}
//Zad.5
//import java.util.Scanner;
//
//class ObwodTrojkata {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Podaj długość pierwszego boku (a): ");
//        int a = scanner.nextInt();
//
//        System.out.print("Podaj długość drugiego boku (b): ");
//        int b = scanner.nextInt();
//
//        System.out.print("Podaj długość trzeciego boku (c): ");
//        int c = scanner.nextInt();
//
//        int obwod = a + b + c;
//
//        System.out.println("Obwód trójkąta wynosi: " + obwod);
//
//        scanner.close();
//    }
//}
//Zad.6

//import java.util.Scanner;
//
//class OdwrotnaKolejnosc {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Podaj pierwsze slowo: ");
//        String a = scanner.nextLine();
//
//        System.out.print("Podaj drugie slowo: ");
//        String b = scanner.nextLine();
//
//        System.out.print("Podaj trzecie slowo: ");
//        String c = scanner.nextLine();
//
//        System.out.println(c + ", " + b + ", " + a);
//
//        scanner.close();
//    }
//}

//Zad.7

//import java.util.Scanner;
//
//class LiczbaZnakow {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Podaj slowo: ");
//        String slowo = scanner.nextLine();
//
//        System.out.println("Liczba znakow: " + slowo.length());
//
//        scanner.close();
//    }
//}

//Zad.8

//class Dzielenie {
//    public static void main(String[] args) {
//
//        int x = 5;
//        int y = 2;
//
//        double wynik = (double) x / y;
//
//        System.out.println(wynik);
//    }
//}

//Zad.9

//import java.util.Scanner;
//
//class WielkieLitery {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Podaj slowo: ");
//        String slowo = scanner.nextLine();
//
//        System.out.println(slowo.toUpperCase());
//
//        scanner.close();
//    }
//}

//Zad.10


import java.util.Scanner;

class PoleKola {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj promien kola: ");
        int r = scanner.nextInt();

        double pole = Math.PI * r * r;

        System.out.println("Pole kola wynosi: " + pole);

        scanner.close();
    }
}










