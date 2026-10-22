//ZAD.1 :
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Podaj ciąg znaków: ");
//        String tekst = scanner.nextLine();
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
//        System.out.println("Ostatni znak '" + ostatniZnak
//                + "' występuje " + licznik + " razy.");
//
//        scanner.close();
//    }
//}
//ZAD.2 :
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Podaj ciąg znaków: ");
//        String tekst = scanner.nextLine();
//
//        String odwrocony = "";
//
//        for (int i = tekst.length() - 1; i >= 0; i--) {
//            odwrocony += tekst.charAt(i);
//        }
//
//        System.out.println("Odwrócony ciąg: " + odwrocony);
//
//        scanner.close();
//    }
//}
//ZAD.3 :
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Podaj tekst:");
//        String tekst = scanner.nextLine();
//
//        int suma = 0;
//        String liczba = "";
//
//        for (int i = 0; i < tekst.length(); i++) {
//            char znak = tekst.charAt(i);
//
//            if (Character.isDigit(znak)) {
//                liczba += znak;
//            } else if (!liczba.isEmpty()) {
//                suma += Integer.parseInt(liczba);
//                liczba = "";
//            }
//        }
//
//        if (!liczba.isEmpty()) {
//            suma += Integer.parseInt(liczba);
//        }
//
//        int wynik = 0;
//
//        while (suma > 0) {
//            wynik += suma % 10;
//            suma /= 10;
//        }
//
//        System.out.println("Wynik: " + wynik);
//
//        scanner.close();
//    }
//}
//ZAD.4 :
import java.util.Scanner;
import java.util.Stack;
public class SprawdzNawiasy {
    public static boolean czyPoprawneLicznik(String wyrazenie) {
        int licznik = 0;
        for (char c : wyrazenie.toCharArray()) {
            if (c == '(') {
                licznik++;
            } else if (c == ')') {
                licznik--;
                if (licznik < 0) {
                    return false;
                }
            }
        }
        return licznik == 0;
    }
    public static boolean czyPoprawneStos(String wyrazenie) {
        Stack<Character> stos = new Stack<>();
        for (char c : wyrazenie.toCharArray()) {
            if (c == '(') {
                stos.push(c);
            } else if (c == ')') {
                if (stos.isEmpty()) {
                    return false;
                }
                stos.pop();
            }
        }
        return stos.isEmpty();
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj wyrażenie arytmetyczne: ");
        String wyrazenie = scanner.nextLine();

        if (czyPoprawneLicznik(wyrazenie)) {
            System.out.println("Wynik: OK");
        } else {
            System.out.println("Wynik: Błędne sparowanie nawiasów");}
        scanner.close();
    }
}
