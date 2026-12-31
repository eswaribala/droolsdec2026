package com.qualizeal.cepapp;

import org.kie.api.runtime.KieContainer;

import java.util.*;

import static com.qualizeal.southwestapp.cep.CepScenarios.*;

public final class CepConsole {
    private CepConsole() { }
    public static void run(KieContainer container) {
        System.out.println("CEP console (virtual time; whole INR amounts)");
        System.out.println("book ID CUSTOMER SEATS AMOUNT | pay ID AMOUNT | advance SECONDS | memory | quit");
        Set<String> ids = new HashSet<>();
        try (CepSession s = new CepSession(container, "lab8");
             Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("t=" + s.nowSeconds() + "s > ");
                if (!scanner.hasNextLine()) break;
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] p = line.split("\\s+");
                try {
                    switch (p[0].toLowerCase()) {
                        case "quit" -> { return; }
                        case "book" -> {
                            if (p.length != 5) throw new IllegalArgumentException("book ID CUSTOMER SEATS AMOUNT");
                            int seats = Integer.parseInt(p[3]);
                            long amount = Long.parseLong(p[4]);
                            if (seats <= 0 || amount <= 0) throw new IllegalArgumentException("Use positive values");
                            if (!ids.add(p[1])) throw new IllegalArgumentException("Booking ID already used");
                            s.insert(BOOKINGS, s.booking(p[1], p[2], seats, amount));
                        }
                        case "pay" -> {
                            if (p.length != 3) throw new IllegalArgumentException("pay ID AMOUNT");
                            long amount = Long.parseLong(p[2]);
                            if (amount <= 0) throw new IllegalArgumentException("Use positive amount");
                            s.insert(PAYMENTS, s.payment(p[1], amount));
                        }
                        case "advance" -> {
                            if (p.length != 2) throw new IllegalArgumentException("advance SECONDS");
                            s.advance(Long.parseLong(p[1]));
                        }
                        case "memory" -> {
                            System.out.println("Bookings=" + s.count(BOOKINGS) + ", payments=" + s.count(PAYMENTS));
                            continue;
                        }
                        default -> throw new IllegalArgumentException("Unknown command");
                    }
                    List<String> out = new ArrayList<>();
                    checkpoint(s, out, line);
                    out.forEach(System.out::println);
                } catch (IllegalArgumentException e) {
                    System.out.println("Input error: " + e.getMessage());
                }
            }
        }
    }
}
