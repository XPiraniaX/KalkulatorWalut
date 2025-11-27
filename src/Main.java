import model.*;
import observer.Observer;
import parser.XmlParser;
import state.*;
import strategy.*;

import java.io.File;
import java.util.Scanner;

public class Main implements Observer {

    private static InputState state = new ValidState();

    public static void main(String[] args) throws Exception {

        Main app = new Main();

        ExchangeTable table = new ExchangeTable();
        table.setObserver(app);

        XmlParser parser = new XmlParser();
        table = parser.load(new File("a230z251127.xml"));

        System.out.println("\n|===================== TABELA KURSÓW ======================|");
        System.out.printf("|%-6s %-40s %-10s|%n", "KOD", "NAZWA", "KURS (PLN)");
        System.out.printf("|----------------------------------------------------------|%n");
        // uzycie wzorca iterator
        for (Rate r : table) {
            System.out.printf("|%-6s %-40s %-10.4f|%n", r.code, r.name, r.value);
        }
        System.out.println("|==========================================================|\n");

        Converter converter = new DefaultConverter(table);

        Scanner sc = new Scanner(System.in);

        System.out.print("Kwota: ");
        double amount = 0;
        if (sc.hasNextDouble()) {
            amount = sc.nextDouble();
        } else {
            state = new InvalidState();
            System.out.println("Nieprawidłowa kwota!");
            sc.next();
            return;
        }

        if (amount <= 0) {
            state = new InvalidState();
            System.out.println("Kwota musi być większa od 0!");
            return;
        }

        System.out.print("Waluta źródłowa: ");
        String from = sc.next().toUpperCase();

        System.out.print("Waluta docelowa: ");
        String to = sc.next().toUpperCase();

        if (table.find(from) == null || table.find(to) == null) {
            state = new InvalidState();
            System.out.println("Zła waluta!");
        } else {
            state = new ValidState();
            double result = converter.convert(amount, from, to);
            System.out.println("Wynik: " + result + " " + to);
        }
    }
    // uzycie wzorca obserwator
    public void update() {
        System.out.println("Tabela kursów załadowana.");
    }
}
