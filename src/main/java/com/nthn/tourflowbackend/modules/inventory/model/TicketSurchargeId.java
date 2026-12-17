package com.nthn.tourflowbackend.modules.inventory.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public record TicketSurchargeId(
    @Column(name = "tour_ticket_id", nullable = false) Integer tourTicketId,
    @Column(name = "surcharge_id", nullable = false) Integer surchargeId)
    implements Serializable {}
