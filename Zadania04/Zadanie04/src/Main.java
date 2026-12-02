//Zad.1
// class Main {
//    public static void main(String[] args) {
//        int[] parzysta = {10, 20, 30, 40};
//        String[] nieparzysta = {"Ala", "ma", "kota", "i", "psa"};
//
//        System.out.println("Tablica parzysta:");
//        for (int i = 0; i < parzysta.length; i += 2) {
//            System.out.println(parzysta[i]);
//        }
//
//        System.out.println("Tablica nieparzysta:");
//        for (int i = 0; i < nieparzysta.length; i += 2) {
//            System.out.println(nieparzysta[i]);
//        }
//    }
//}

//Zad.2
//public class Main {
//    public static void main(String[] args) {
//        int[] liczby = {4, 17, -3, 25, 8};
//        int najwieksza = liczby[0];
//
//        for (int liczba : liczby) {
//            if (liczba > najwieksza) {
//                najwieksza = liczba;
//            }
//        }
//
//        System.out.println("Największa liczba: " + najwieksza);
//    }
//}

//Zad.3
//public class Main {
//    public static void main(String[] args) {
//        String[] slowa = {"Ala", "ma", "kota"};
//
//        for (String slowo : slowa) {
//            System.out.println(slowo.toUpperCase());
//        }
//    }
//}

//Zad.4
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        String[] slowa = new String[5];
//
//        for (int i = 0; i < slowa.length; i++) {
//            System.out.print("Podaj słowo " + (i + 1) + ": ");
//            slowa[i] = scanner.nextLine();
//        }
//
//        for (int i = slowa.length - 1; i >= 0; i--) {
//            String odwrocone = new StringBuilder(slowa[i]).reverse().toString();
//            System.out.println(odwrocone);
//        }
//
//        scanner.close();
//    }
//}

//Zad.5
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int[] liczby = new int[8];
//
//        for (int i = 0; i < liczby.length; i++) {
//            System.out.print("Podaj liczbę " + (i + 1) + ": ");
//            liczby[i] = scanner.nextInt();
//        }
//
//        for (int i = 0; i < liczby.length - 1; i++) {
//            for (int j = 0; j < liczby.length - 1 - i; j++) {
//                if (liczby[j] > liczby[j + 1]) {
//                    int tymczasowa = liczby[j];
//                    liczby[j] = liczby[j + 1];
//                    liczby[j + 1] = tymczasowa;
//                }
//            }
//        }
//
//        System.out.print("Posortowane liczby: ");
//        for (int liczba : liczby) {
//            System.out.print(liczba + " ");
//        }
//
//        scanner.close();
//    }
//}

//Zad.6
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int[] liczby = new int[5];
//
//        for (int i = 0; i < liczby.length; i++) {
//            System.out.print("Podaj nieujemną liczbę całkowitą " + (i + 1) + ": ");
//            liczby[i] = scanner.nextInt();
//
//            if (liczby[i] < 0) {
//                System.out.println("Silnia nie jest określona dla liczb ujemnych.");
//                scanner.close();
//                return;
//            }
//        }
//
//        for (int liczba : liczby) {
//            long silnia = 1;
//
//            for (int i = 2; i <= liczba; i++) {
//                silnia *= i;
//            }
//
//            System.out.println(liczba + "! = " + silnia);
//        }
//
//        scanner.close();
//    }
//}

//Zad.7
//import java.util.Arrays;
//
//public class Main {
//    public static void main(String[] args) {
//        String[] pierwsza = {"Ala", "ma", "kota"};
//        String[] druga = {"Ala", "ma", "kota"};
//
//        if (Arrays.equals(pierwsza, druga)) {
//            System.out.println("Tablice są takie same.");
//        } else {
//            System.out.println("Tablice są różne.");
//        }
//    }
//}

//Zad.8
//import java.util.Random;
//
//public class Main {
//    public static void main(String[] args) {
//        Random random = new Random();
//        int[] liczby = new int[10];
//
//        int suma = 0;
//
//        for (int i = 0; i < liczby.length; i++) {
//            liczby[i] = random.nextInt(21) - 10; // od -10 do 10
//            suma += liczby[i];
//        }
//
//        int najmniejsza = liczby[0];
//        int najwieksza = liczby[0];
//
//        System.out.print("Tablica: ");
//        for (int liczba : liczby) {
//            System.out.print(liczba + " ");
//            if (liczba < najmniejsza) najmniejsza = liczba;
//            if (liczba > najwieksza) najwieksza = liczba;
//        }
//
//        double srednia = (double) suma / liczby.length;
//        int mniejszych = 0;
//        int wiekszych = 0;
//
//        for (int liczba : liczby) {
//            if (liczba < srednia) mniejszych++;
//            if (liczba > srednia) wiekszych++;
//        }
//
//        System.out.println("\nNajmniejsza: " + najmniejsza);
//        System.out.println("Największa: " + najwieksza);
//        System.out.println("Średnia: " + srednia);
//        System.out.println("Mniejszych od średniej: " + mniejszych);
//        System.out.println("Większych od średniej: " + wiekszych);
//
//        System.out.print("Od końca: ");
//        for (int i = liczby.length - 1; i >= 0; i--) {
//            System.out.print(liczby[i] + " ");
//        }
//    }
//}

//Zad.9
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int[] liczby = new int[20];
        int[] wystapienia = new int[11];
        for (int i = 0; i < liczby.length; i++) {
            liczby[i] = random.nextInt(10) + 1;
            wystapienia[liczby[i]]++;
        }

        System.out.print("Tablica: ");
        for (int liczba : liczby) {
            System.out.print(liczba + " ");
        }

        System.out.println("\nCzęstość występowania:");
        for (int liczba = 1; liczba <= 10; liczba++) {
            System.out.println(liczba + ": " + wystapienia[liczba]);
        }
    }
}