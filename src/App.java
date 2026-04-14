public class App {
    public static void main(String[] args) {

        System.out.println("=== Demo: Olika typer av undantag ===\n");

        // 1. ArithmeticException - division med noll
        System.out.println("--- 1. ArithmeticException ---");
        try {
            int resultat = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Fångat ArithmeticException: " + e.getMessage());
        }

        // 2. ArrayIndexOutOfBoundsException - index utanför array
        System.out.println("\n--- 2. ArrayIndexOutOfBoundsException ---");
        try {
            int[] tal = {1, 2, 3};
            System.out.println(tal[10]); // finns inget index 10
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Fångat ArrayIndexOutOfBoundsException: " + e.getMessage());
        }

        // 3. NumberFormatException - ogiltig texttolkning till tal
        System.out.println("\n--- 3. NumberFormatException ---");
        try {
            int tal = Integer.parseInt("abc"); // "abc" är inte ett tal
        } catch (NumberFormatException e) {
            System.out.println("Fångat NumberFormatException: " + e.getMessage());
        }

        // 4. NullPointerException - använder null-referens
        System.out.println("\n--- 4. NullPointerException ---");
        try {
            String text = null;
            System.out.println(text.length()); // text är null!
        } catch (NullPointerException e) {
            System.out.println("Fångat NullPointerException: text är null!");
        }

        // 5. IllegalArgumentException - eget undantag med ogiltigt argument
        System.out.println("\n--- 5. IllegalArgumentException (eget) ---");
        try {
            setÅlder(-5); // negativt ålder är ogiltigt
        } catch (IllegalArgumentException e) {
            System.out.println("Fångat IllegalArgumentException: " + e.getMessage());
        }

        // 6. Eget undantag (anpassat Exception)
        System.out.println("\n--- 6. Eget anpassat undantag ---");
        try {
            logga(""); // tom logg ska ge fel
        } catch (TomLoggException e) {
            System.out.println("Fångat TomLoggException: " + e.getMessage());
        }

        System.out.println("\n=== Programmet fortsätter efter alla fångade undantag! ===");
    }

    // Metod som kastar IllegalArgumentException
    public static void setÅlder(int ålder) {
        if (ålder < 0 || ålder > 150) {
            throw new IllegalArgumentException("Ålder måste vara mellan 0 och 150, fick: " + ålder);
        }
        System.out.println("Ålder satt till: " + ålder);
    }

    // Metod som kastar eget undantag
    public static void logga(String meddelande) throws TomLoggException {
        if (meddelande == null || meddelande.trim().isEmpty()) {
            throw new TomLoggException("Loggmeddelandet får inte vara tomt!");
        }
        System.out.println("[LOGG]: " + meddelande);
    }
}

// Eget anpassat undantag (extends Exception)
class TomLoggException extends Exception {
    public TomLoggException(String meddelande) {
        super(meddelande);
    }
}
