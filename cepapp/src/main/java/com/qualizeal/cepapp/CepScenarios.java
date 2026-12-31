package com.qualizeal.cepapp;

import com.qualizeal.southwestapp.cep.models.*;
import org.kie.api.runtime.KieContainer;

import java.util.ArrayList;
import java.util.List;

public final class CepScenarios {
    public static final String BOOKINGS = "BookingStream";
    public static final String PAYMENTS = "PaymentStream";
    public static final String HEARTBEATS = "HeartbeatStream";
    private final KieContainer container;

    public CepScenarios(KieContainer container) { this.container = container; }

    /** Run one isolated exercise and return its stable console trace. */
    public List<String> run(int lab) {
        List<String> out = new ArrayList<>();
        out.add("=== LAB " + lab + " ===");
        try (CepSession s = new CepSession(container, "lab" + lab)) {
            switch (lab) {
                case 1 -> lab1(s, out);
                case 2 -> lab2(s, out);
                case 3 -> lab3(s, out);
                case 4 -> lab4(s, out);
                case 5 -> lab5(s, out);
                case 6 -> lab6(s, out);
                case 7 -> lab7(s, out);
                case 8 -> lab8(s, out);
                default -> throw new IllegalArgumentException("Lab must be 1 through 8");
            }
        }
        return List.copyOf(out);
    }

    public static void checkpoint(CepSession s, List<String> out, String label) {
        CepSession.Batch batch = s.fire();
        out.add("t=" + s.nowSeconds() + "s | " + label + " | fired=" + batch.fired());
        out.addAll(batch.alerts());
    }
    private void book(CepSession s, String id, String customer, int seats, long amount) {
        s.insert(BOOKINGS, s.booking(id, customer, seats, amount));
    }
    private void pay(CepSession s, String id, long amount) {
        s.insert(PAYMENTS, s.payment(id, amount));
    }

    private void lab1(CepSession s, List<String> out) {
        s.insert(s.booking("B001", "C001", 8, 60000));
        s.insert(s.booking("B002", "C002", 2, 12000));
        s.insert(s.booking("B003", "C003", 6, 30000));
        s.insert(s.booking("B004", "C004", 2, 75000));
        checkpoint(s, out, "declared events");
        out.add("Default facts=" + s.defaultCount());
    }

    private void lab2(CepSession s, List<String> out) {
        s.insert(s.booking("B001", "C001", 1, 2000));
        checkpoint(s, out, "first booking");
        s.advance(20);
        s.insert(s.booking("B002", "C001", 1, 2100));
        checkpoint(s, out, "same customer after 20s");
        s.advance(35);
        s.insert(s.booking("B003", "C001", 1, 2200));
        checkpoint(s, out, "35s gap (outside range)");
        s.advance(1);
        s.insert(s.booking("B004", "C002", 1, 2300));
        s.insert(new OperationEvent("F01", "FLIGHT", s.nowMillis(), 120000));
        checkpoint(s, out, "different customer; flight interval");
        s.advance(10);
        s.insert(new OperationEvent("M01", "MEAL", s.nowMillis(), 10000));
        checkpoint(s, out, "meal within flight interval");
    }

    private void lab3(CepSession s, List<String> out) {
        book(s, "B101", "C001", 1, 5000);
        checkpoint(s, out, "booking inserted");
        s.advance(10);
        pay(s, "B101", 1000);
        checkpoint(s, out, "wrong amount");
        s.advance(10);
        pay(s, "B999", 5000);
        pay(s, "B101", 5000);
        checkpoint(s, out, "matching and orphan payments");
        s.advance(301);
        pay(s, "B101", 5000);
        checkpoint(s, out, "late payment");
        out.add("BookingStream facts=" + s.count(BOOKINGS));
        out.add("PaymentStream facts=" + s.count(PAYMENTS));
    }

    private void lab4(CepSession s, List<String> out) {
        book(s, "B201", "C001", 1, 2000);
        checkpoint(s, out, "first");
        s.advance(10);
        book(s, "B202", "C002", 1, 2000);
        checkpoint(s, out, "second");
        s.advance(10);
        book(s, "B203", "C003", 1, 2000);
        checkpoint(s, out, "third meets threshold");
        s.advance(41);
        checkpoint(s, out, "oldest outside 60s window");
        out.add("BookingStream retained facts=" + s.count(BOOKINGS));
        book(s, "B204", "C004", 1, 2000);
        checkpoint(s, out, "new event restores threshold");
    }

    private void lab5(CepSession s, List<String> out) {
        for (int i = 1; i <= 6; i++) {
            book(s, "B30" + i, "C00" + i, 1, i * 10000L);
            checkpoint(s, out, "insert B30" + i);
            if (i < 6) s.advance(1);
        }
        out.add("BookingStream retained facts=" + s.count(BOOKINGS));
    }

    private void lab6(CepSession s, List<String> out) {
        s.insert(HEARTBEATS, new HeartbeatEvent("PAYMENT_GATEWAY", s.nowMillis()));
        checkpoint(s, out, "heartbeat");
        out.add("HeartbeatStream facts=" + s.count(HEARTBEATS));
        s.advance(29);
        checkpoint(s, out, "before expiry");
        out.add("HeartbeatStream facts=" + s.count(HEARTBEATS));
        s.advance(2);
        checkpoint(s, out, "after expiry");
        out.add("HeartbeatStream facts=" + s.count(HEARTBEATS));
    }

    private void lab7(CepSession s, List<String> out) {
        book(s, "B401", "C001", 1, 10000);
        book(s, "B402", "C002", 1, 12000);
        checkpoint(s, out, "two unpaid bookings");
        s.advance(120);
        pay(s, "B401", 10000);
        checkpoint(s, out, "one receives payment");
        s.advance(179);
        checkpoint(s, out, "before deadline");
        s.advance(2);
        checkpoint(s, out, "past deadline");
    }

    private void lab8(CepSession s, List<String> out) {
        book(s, "B501", "C001", 2, 20000);
        checkpoint(s, out, "first booking");
        s.advance(10);
        book(s, "B502", "C002", 2, 30000);
        checkpoint(s, out, "second booking");
        s.advance(10);
        book(s, "B503", "C003", 3, 40000);
        checkpoint(s, out, "third booking");
        s.advance(20);
        pay(s, "B501", 20000);
        checkpoint(s, out, "payment confirmed");
        s.advance(282);
        checkpoint(s, out, "past all payment deadlines");
        out.add("BookingStream facts=" + s.count(BOOKINGS));
        out.add("PaymentStream facts=" + s.count(PAYMENTS));
    }
}
