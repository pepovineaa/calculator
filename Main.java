import java.util.*;

public class SuperCalc {
    private static final Map<String, Map<String, String>> LANG = new HashMap<>();
    private static String lang = "EN";

    static {
        // EN
        Map<String, String> en = new HashMap<>();
        en.put("welcome", "Welcome to SuperCalc 3000!");
        en.put("choose_lang", "Choose language: EN, SK, CZ");
        en.put("menu", "Choose operation: +, -, *, /, pow, sqrt, fact, currency");
        en.put("first_num", "Enter first number:");
        en.put("second_num", "Enter second number:");
        en.put("result", "Result:");
        en.put("invalid", "Invalid option!");
        LANG.put("EN", en);

        // SK
        Map<String, String> sk = new HashMap<>();
        sk.put("welcome", "Vitaj v SuperCalc 3000!");
        sk.put("choose_lang", "Vyber jazyk: EN, SK, CZ");
        sk.put("menu", "Vyber operáciu: +, -, *, /, pow, sqrt, fact, currency");
        sk.put("first_num", "Zadaj prvé číslo:");
        sk.put("second_num", "Zadaj druhé číslo:");
        sk.put("result", "Výsledok:");
        sk.put("invalid", "Neplatná možnosť!");
        LANG.put("SK", sk);

        // CZ
        Map<String, String> cz = new HashMap<>();
        cz.put("welcome", "Vítej v SuperCalc 3000!");
        cz.put("choose_lang", "Vyber jazyk: EN, SK, CZ");
        cz.put("menu", "Vyber operaci: +, -, *, /, pow, sqrt, fact, currency");
        cz.put("first_num", "Zadej první číslo:");
        cz.put("second_num", "Zadej druhé číslo:");
        cz.put("result", "Výsledek:");
        cz.put("invalid", "Neplatná volba!");
        LANG.put("CZ", cz);
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        loadingAnimation("Starting SuperCalc 3000", 3);

        System.out.println("Choose language: EN, SK, CZ");
        lang = sc.nextLine().toUpperCase();
        if (!LANG.containsKey(lang)) lang = "EN";

        System.out.println(get("welcome"));
        while (true) {
            System.out.println(get("menu"));
            String op = sc.nextLine();

            switch (op) {
                case "+" -> System.out.println(get("result") + " " + (getNum(sc, get("first_num")) + getNum(sc, get("second_num"))));
                case "-" -> System.out.println(get("result") + " " + (getNum(sc, get("first_num")) - getNum(sc, get("second_num"))));
                case "*" -> System.out.println(get("result") + " " + (getNum(sc, get("first_num")) * getNum(sc, get("second_num"))));
                case "/" -> {
                    double a = getNum(sc, get("first_num"));
                    double b = getNum(sc, get("second_num"));
                    if (b != 0) System.out.println(get("result") + " " + (a / b));
                    else System.out.println("Division by zero!");
                }
                case "pow" -> System.out.println(get("result") + " " + Math.pow(getNum(sc, get("first_num")), getNum(sc, get("second_num"))));
                case "sqrt" -> System.out.println(get("result") + " " + Math.sqrt(getNum(sc, get("first_num"))));
                case "fact" -> {
                    int n = (int) getNum(sc, get("first_num"));
                    System.out.println(get("result") + " " + factorial(n));
                }
                case "currency" -> {
                    double eur = getNum(sc, "Enter amount in EUR:");
                    System.out.println("USD: " + (eur * 1.09));
                    System.out.println("CZK: " + (eur * 24.5));
                }
                default -> System.out.println(get("invalid"));
            }
        }
    }

    private static double getNum(Scanner sc, String msg) {
        System.out.println(msg);
        return sc.nextDouble();
    }

    private static String get(String key) {
        return LANG.get(lang).get(key);
    }

    private static long factorial(int n) {
        return (n <= 1) ? 1 : n * factorial(n - 1);
    }

    private static void loadingAnimation(String text, int seconds) throws InterruptedException {
        System.out.print(text);
        for (int i = 0; i < seconds; i++) {
            Thread.sleep(500);
            System.out.print(".");
        }
        System.out.println("\n");
    }
}