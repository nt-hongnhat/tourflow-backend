package com.nthn.tourflowbackend.modules.inventory.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.inventory.model.Surcharge;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurcharge;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurchargeId;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "ticket_surcharge")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class TicketSurchargeEntity extends BaseAuditEntity<TicketSurchargeId>
    implements TicketSurcharge {

  @EmbeddedId private TicketSurchargeId id;

  @MapsId("surchargeId")
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "surcharge_id", nullable = false)
  private SurchargeEntity surcharge;

  @MapsId("tourTicketId")
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tour_ticket_id", nullable = false)
  private TourTicketEntity tourTicket;

  @Override
  public TicketSurcharge setSurcharge(final Surcharge surcharge) {
    this.surcharge = (SurchargeEntity) surcharge;
    return this;
  }

  @Override
  public TicketSurcharge setTourTicket(final TourTicket tourTicket) {
    this.tourTicket = (TourTicketEntity) tourTicket;
    return this;
  }
}
