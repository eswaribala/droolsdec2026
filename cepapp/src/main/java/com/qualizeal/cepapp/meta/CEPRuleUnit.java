package com.qualizeal.cepapp.meta;

import com.qualizeal.cepapp.models.BookingEvent;
import com.qualizeal.cepapp.models.HeartbeatEvent;
import com.qualizeal.cepapp.models.OperationEvent;
import com.qualizeal.cepapp.models.PaymentEvent;
import lombok.Data;
import org.drools.ruleunits.api.DataSource;
import org.drools.ruleunits.api.DataStream;
import org.drools.ruleunits.api.RuleUnitData;


public class CEPRuleUnit implements RuleUnitData {
    private final DataStream<BookingEvent> bookingEvents = DataSource.createStream();
    //private final DataSource<PaymentEvent> paymentEvents = DataSource.createStream();
   // private final DataSource<OperationEvent> operationEvents = DataSource.createStream();
  //  private final DataSource<HeartbeatEvent> heartbeatEvents = DataSource.createStream();

    public DataStream<BookingEvent> getBookingEvents() {
        return bookingEvents;
    }

  //  public DataSource<PaymentEvent> getPaymentEvents() {
    //    return paymentEvents;
  //  }

   // public DataSource<OperationEvent> getOperationEvents() {
   //     return operationEvents;
  //  }

    //public DataSource<HeartbeatEvent> getHeartbeatEvents() {
    //    return heartbeatEvents;
   // }
}
