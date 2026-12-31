package com.qualizeal.cepapp.meta.lab6;

import com.qualizeal.cepapp.models.*;
import com.qualizeal.cepapp.meta.CepUnitData;
import org.drools.ruleunits.api.DataSource;
import org.drools.ruleunits.api.DataStream;
import org.drools.ruleunits.api.conf.Clock;
import org.drools.ruleunits.api.conf.ClockType;
import org.drools.ruleunits.api.conf.EventProcessing;
import org.drools.ruleunits.api.conf.EventProcessingType;

import java.util.ArrayList;
import java.util.List;

/** Lab 6: stateful Rule Unit with engine-managed event processing. */
@EventProcessing(EventProcessingType.STREAM)
@Clock(ClockType.PSEUDO)
public class HeartbeatExpiryUnit implements CepUnitData {
    private final DataStream<HeartbeatEvent> heartbeatEvents = DataSource.createStream();
    private final List<String> alerts = new ArrayList<>();

    public DataStream<HeartbeatEvent> getHeartbeatEvents() { return heartbeatEvents; }
    @Override public void appendHeartbeat(HeartbeatEvent event) { heartbeatEvents.append(event); }
    @Override public List<String> getAlerts() { return alerts; }
}
