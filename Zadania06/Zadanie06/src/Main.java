//Zad.1
//public class Main {
//    static int zwrocWiek() {
//        return 17;
//    }
//
//    public static void main(String[] args) {
//        System.out.println(zwrocWiek());
//    }
//}

//Zad.2
//public class Main {
//    static String zwrocImie() {
//        return "Bartek";
//    }
//
//    public static void main(String[] args) {
//        System.out.println(zwrocImie());
//    }
//}

//Zad.3
//public class Main {
//    static void oblicz(int a, int b) {
//        System.out.println("Suma: " + (a + b));
//        System.out.println("Różnica: " + (a - b));
//        System.out.println("Iloczyn: " + (a * b));
//    }
//
//    public static void main(String[] args) {
//        oblicz(4, 6);
//    }
//}

//Zad.4
//public class Main {
//    static boolean czyParzysta(int liczba) {
//        return liczba % 2 == 0;
//    }
//
//    public static void main(String[] args) {
//        System.out.println(czyParzysta(7));
//    }
//}

//Zad.5
//public class Main {
//    static boolean podzielnaPrzez3i5(int liczba) {
//        return liczba % 3 == 0 && liczba % 5 == 0;
//    }
//
//    public static void main(String[] args) {
//        System.out.println(podzielnaPrzez3i5(30));
//    }
//}

//Zad.6
//public class Main {
//    static double doTrzeciejPotegi(double liczba) {
//        return liczba * liczba * liczba;
//    }
//
//    public static void main(String[] args) {
//        System.out.println(doTrzeciejPotegi(5));
//    }
//}

//Zad.7
//public class Main {
//    static double pierwiastek(double liczba) {
//        return Math.sqrt(liczba);
//    }
//
//    public static void main(String[] args) {
//        System.out.println(pierwiastek(100));
//    }
//}

//Zad.8
//public class Main {
//    static boolean czyProstokatny(double a, double b, double c) {
//        if (a <= 0 || b <= 0 || c <= 0) {
//            return false;
//        }
//
//        double[] boki = {a, b, c};
//        java.util.Arrays.sort(boki);
//
//        return boki[0] * boki[0] + boki[1] * boki[1]
//                == boki[2] * boki[2];
//    }
//
//    public static void main(String[] args) {
//        System.out.println(czyProstokatny(3, 4, 5));
//    }
//}

//Zad.9
//public class Main {
//    static char ostatniZnak(String tekst) {
//        if (tekst == null || tekst.isEmpty()) {
//            throw new IllegalArgumentException("Tekst nie może być pusty.");
//        }
//
//        return tekst.charAt(tekst.length() - 1);
//    }
//
//    public static void main(String[] args) {
//        System.out.println(ostatniZnak("Witaj"));
//    }
//}

//Zad.10
//public class Main {
//    static boolean czyPalindrom(String tekst) {
//        if (tekst == null) {
//            return false;
//        }
//
//        String malymiLiterami = tekst.toLowerCase();
//        String odwrocony = new StringBuilder(malymiLiterami).reverse().toString();
//
//        return malymiLiterami.equals(odwrocony);
//    }
//
//    public static void main(String[] args) {
//        System.out.println(czyPalindrom("Kajak"));
//        System.out.println(czyPalindrom("kot"));
//    }
//}

//Zad.11
//public class Main {
//    static int sumaTablicy(int[] liczby) {
//        int suma = 0;
//
//        for (int liczba : liczby) {
//            suma += liczba;
//        }
//
//        return suma;
//    }
//
//    public static void main(String[] args) {
//        int[] liczby = {1, 7, 20, 100};
//        System.out.println(sumaTablicy(liczby));
//    }
//}

//Zad.12
public class Main {
    static int zliczWystapienia(String tekst, char znak) {
        int licznik = 0;

        for (int i = 0; i < tekst.length(); i++) {
            if (tekst.charAt(i) == znak) {
                licznik++;
            }
        }

        return licznik;
    }

    public static void main(String[] args) {
        int liczbaLiterA = zliczWystapienia("Ala ma kota", 'a');
        System.out.println(liczbaLiterA);
    }
}