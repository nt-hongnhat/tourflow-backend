package com.nthn.tourflowbackend.modules.tour.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public record TourDestinationId(
    @Column(name = "tour_id", nullable = false) Integer tourId,
    @Column(name = "place_id", nullable = false) Integer placeId)
    implements Serializable {}
