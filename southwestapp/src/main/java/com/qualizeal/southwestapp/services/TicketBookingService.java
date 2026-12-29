package com.qualizeal.southwestapp.services;

import com.qualizeal.southwestapp.models.Flight;
import com.qualizeal.southwestapp.models.Route;
import com.qualizeal.southwestapp.models.Schedule;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class TicketBookingService {

    private final KieContainer kieContainer;

    public void evaluateFacts(Object... facts) {
        List<Flight> flights = null;
        List<Route> routes = null;
        List<Schedule> schedules = null;


        for(Object fact : facts) {
            log.info("Inserting fact: {}", fact);
            //need flight list
            if(fact instanceof Flight) {
                if(flights == null) {
                    flights = new ArrayList<>();
                }
                flights.add((Flight) fact);
            } else if(fact instanceof Route) {
                if(routes == null) {
                    routes = new ArrayList<>();
                }
                routes.add((Route) fact);
            } else if(fact instanceof Schedule) {
                if(schedules == null) {
                    schedules = new ArrayList<>();
                }
                schedules.add((Schedule) fact);
            }
        }
        KieSession kieSession = kieContainer.newKieSession("flightValidationStateful");
        int factCount=0;
        // Insert the facts into the KieSession
        if(flights != null) {
             flights.forEach(kieSession::insert);
           factCount = kieSession.fireAllRules();
        }



    }


}
