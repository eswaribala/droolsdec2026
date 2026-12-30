package com.qualizeal.southwestruleunitapp.schedulers;


import com.qualizeal.southwestruleunitapp.models.BookingEvent;
import com.qualizeal.southwestruleunitapp.services.BookingEventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Random;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class BookingEventScheduler {

    private final BookingEventService bookingEventService;

    private final Random random = new Random();

    @Scheduled(fixedRate = 5000, initialDelay = 3000)
    public void generateBookingEvent() {

        String[] flightClasses = {
                "Economy", "Business"
        };

        BookingEvent event = new BookingEvent(
                "BK-" + UUID.randomUUID()
                        .toString().substring(0, 8),
                "C" + random.nextInt(100),
                flightClasses[random.nextInt(2)],
                random.nextInt(10) + 1,
                5000 + random.nextInt(95000)
        );

        log.info("Scheduler triggered booking event");

        bookingEventService.processBookingEvent(event);
    }
}