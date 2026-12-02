//Zad.1
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Podaj tekst: ");
//        String tekst = scanner.nextLine();
//
//        if (tekst.isEmpty()) {
//            System.out.println("Podany tekst jest pusty.");
//            return;
//        }
//
//        char ostatniZnak = tekst.charAt(tekst.length() - 1);
//        int licznik = 0;
//
//        for (int i = 0; i < tekst.length(); i++) {
//            if (tekst.charAt(i) == ostatniZnak) {
//                licznik++;
//            }
//        }
//
//        System.out.println("Ostatni znak występuje " + licznik + " razy.");
//        scanner.close();
//    }
//}

//Zad.2
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Podaj tekst: ");
//        String tekst = scanner.nextLine();
//
//        String odwrocony = new StringBuilder(tekst).reverse().toString();
//
//        System.out.println("Odwrócony tekst: " + odwrocony);
//        scanner.close();
//    }
//}

//Zad.3
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Podaj tekst: ");
//        String tekst = scanner.nextLine();
//
//        int sumaLiczb = 0;
//        int aktualnaLiczba = 0;
//        boolean czyCzytamLiczbe = false;
//
//        for (int i = 0; i < tekst.length(); i++) {
//            char znak = tekst.charAt(i);
//
//            if (Character.isDigit(znak)) {
//                aktualnaLiczba = aktualnaLiczba * 10
//                        + Character.getNumericValue(znak);
//                czyCzytamLiczbe = true;
//            } else if (czyCzytamLiczbe) {
//                sumaLiczb += aktualnaLiczba;
//                aktualnaLiczba = 0;
//                czyCzytamLiczbe = false;
//            }
//        }
//
//        if (czyCzytamLiczbe) {
//            sumaLiczb += aktualnaLiczba;
//        }
//
//        int sumaCyfrWyniku = 0;
//        int wynikDoZsumowania = sumaLiczb;
//
//        while (wynikDoZsumowania > 0) {
//            sumaCyfrWyniku += wynikDoZsumowania % 10;
//            wynikDoZsumowania /= 10;
//        }
//
//        System.out.println("Wynik: " + sumaCyfrWyniku);
//        scanner.close();
//    }
//}

//Zad.4
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Podaj wyrażenie: ");
//        String wyrazenie = scanner.nextLine();
//
//        int liczbaNawiasow = 0;
//        boolean poprawne = true;
//
//        for (int i = 0; i < wyrazenie.length(); i++) {
//            char znak = wyrazenie.charAt(i);
//
//            if (znak == '(') {
//                liczbaNawiasow++;
//            } else if (znak == ')') {
//                liczbaNawiasow--;
//
//                if (liczbaNawiasow < 0) {
//                    poprawne = false;
//                    break;
//                }
//            }
//        }
//
//        if (liczbaNawiasow != 0) {
//            poprawne = false;
//        }
//
//        if (poprawne) {
//            System.out.println("OK");
//        } else {
//            System.out.println("Błędne sparowanie nawiasów");
//        }
//
//        scanner.close();
//    }
//}

//Zad.5
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj łańcuch znaków do zaszyfrowania: ");
        String tekst = scanner.nextLine();

        System.out.print("Podaj przesunięcie: ");
        int przesuniecie = scanner.nextInt();

        przesuniecie = ((przesuniecie % 26) + 26) % 26;

        StringBuilder zaszyfrowanyTekst = new StringBuilder();

        for (int i = 0; i < tekst.length(); i++) {
            char znak = tekst.charAt(i);

            if (znak >= 'a' && znak <= 'z') {
                char nowyZnak = (char) ('a' + (znak - 'a' + przesuniecie) % 26);
                zaszyfrowanyTekst.append(nowyZnak);
            } else {
                zaszyfrowanyTekst.append(znak);
            }
        }

        System.out.println("Zaszyfrowany tekst: " + zaszyfrowanyTekst);
        scanner.close();
    }
}