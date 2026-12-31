package com.qualizeal.cepapp;

import com.qualizeal.cepapp.models.*;
import com.qualizeal.cepapp.meta.CepUnitData;
import com.qualizeal.cepapp.meta.lab1.DeclarationUnit;
import com.qualizeal.cepapp.meta.lab2.TemporalUnit;
import com.qualizeal.cepapp.meta.lab3.PaymentCorrelationUnit;
import com.qualizeal.cepapp.meta.lab4.TrafficWindowUnit;
import com.qualizeal.cepapp.meta.lab5.LastFiveUnit;
import com.qualizeal.cepapp.meta.lab6.HeartbeatExpiryUnit;
import com.qualizeal.cepapp.meta.lab7.PaymentTimeoutUnit;
import com.qualizeal.cepapp.meta.lab8.BookingCepUnit;
import org.drools.ruleunits.api.RuleUnitInstance;
import org.drools.ruleunits.api.RuleUnitProvider;
import org.kie.api.time.SessionPseudoClock;

import java.util.List;
import java.util.concurrent.TimeUnit;

/** One isolated, long-lived Rule Unit instance for a complete CEP exercise. */
public final class CepSession implements AutoCloseable {
    private final CepUnitData unit;
    private final RuleUnitInstance<? extends CepUnitData> instance;
    private final SessionPseudoClock clock;

    public CepSession(int lab) {
        unit = switch (lab) {
            case 1 -> new DeclarationUnit();
            case 2 -> new TemporalUnit();
            case 3 -> new PaymentCorrelationUnit();
            case 4 -> new TrafficWindowUnit();
            case 5 -> new LastFiveUnit();
            case 6 -> new HeartbeatExpiryUnit();
            case 7 -> new PaymentTimeoutUnit();
            case 8 -> new BookingCepUnit();
            default -> throw new IllegalArgumentException("Lab must be 1 through 8");
        };
        instance = RuleUnitProvider.get().createRuleUnitInstance(unit);
        clock = instance.getClock();
    }

    public long nowMillis() { return clock.getCurrentTime(); }
    public long nowSeconds() { return nowMillis() / 1000; }

    public void advance(long seconds) {
        if (seconds < 0) throw new IllegalArgumentException("Time must move forward");
        clock.advanceTime(seconds, TimeUnit.SECONDS);
    }

    public BookingEvent booking(String id, String customer, int seats, long amount) {
        return new BookingEvent(id, customer, seats, amount, "Economy", nowMillis());
    }
    public PaymentEvent payment(String id, long amount) {
        return new PaymentEvent(id, amount, nowMillis());
    }

    /** Publication delegates to typed DataStream.append(), not KieSession.insert(). */
    public void insert(String stream, Object event) {
        switch (stream) {
            case "bookingEvents" -> unit.appendBooking((BookingEvent) event);
            case "paymentEvents" -> unit.appendPayment((PaymentEvent) event);
            case "operationEvents" -> unit.appendOperation((OperationEvent) event);
            case "heartbeatEvents" -> unit.appendHeartbeat((HeartbeatEvent) event);
            case "unusedBookings" -> unit.appendUnusedBooking((BookingEvent) event);
            default -> throw new IllegalArgumentException("Unknown data source: " + stream);
        }
    }

    /** DataStream has no size(); count current engine facts via a Rule Unit query. */
    public long count(String stream) {
        String query = switch (stream) {
            case "bookingEvents" -> "FindBookings";
            case "paymentEvents" -> "FindPayments";
            case "operationEvents" -> "FindOperations";
            case "heartbeatEvents" -> "FindHeartbeats";
            case "unusedBookings" -> "FindUnusedBookings";
            default -> throw new IllegalArgumentException("Unknown data source: " + stream);
        };
        return instance.executeQuery(query).size();
    }

    public record Batch(int fired, List<String> alerts) { }

    public Batch fire() {
        int fired = instance.fire();
        List<String> snapshot = unit.getAlerts().stream().sorted().toList();
        unit.getAlerts().clear();
        return new Batch(fired, snapshot);
    }

    @Override public void close() { instance.close(); }
}
