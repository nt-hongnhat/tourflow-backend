package com.nthn.tourflowbackend.modules.inventory.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record TourDepartureCreateRequest(
    @NotNull @Positive Integer tourId,
    @NotNull LocalDate departureDate,
    @NotNull LocalDate returnDate,
    @NotNull @Min(0) Integer maxSlot,
    @NotNull @Min(0) Integer availableSlot,
    @NotBlank @Size(max = 30) String status) {

  @AssertTrue(message = "returnDate must be on or after departureDate")
  public boolean isDateRangeValid() {
    return departureDate == null
        || returnDate == null
        || !returnDate.isBefore(departureDate);
  }

  @AssertTrue(message = "availableSlot must not exceed maxSlot")
  public boolean isSlotRangeValid() {
    return availableSlot == null || maxSlot == null || availableSlot <= maxSlot;
  }
}
