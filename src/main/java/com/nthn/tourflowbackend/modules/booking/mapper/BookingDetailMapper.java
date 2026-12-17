package com.nthn.tourflowbackend.modules.booking.mapper;

import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailResponse;
import com.nthn.tourflowbackend.modules.booking.dto.BookingDetailUpdateRequest;
import com.nthn.tourflowbackend.modules.booking.entity.BookingDetailEntity;
import com.nthn.tourflowbackend.modules.booking.model.Booking;
import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BookingDetailMapper {

  default Integer bookingId(final Booking booking) {
    return Optional.ofNullable(booking).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "booking", ignore = true)
  @Mapping(target = "tourTicket", ignore = true)
  @Mapping(target = "unitPrice", ignore = true)
  @Mapping(target = "surchargeAmount", ignore = true)
  BookingDetailEntity toEntity(BookingDetailCreateRequest request);

  @Mapping(
      target = "bookingId",
      expression = "java(bookingId(detail.getBooking()))")
  @Mapping(
      target = "tourTicketId",
      expression = "java(tourTicketId(detail.getTourTicket()))")
  @Mapping(
      target = "createdAt",
      expression = "java(detail.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(detail.getLastModifiedDate().orElse(null))")
  BookingDetailResponse toResponse(BookingDetail detail);

  List<BookingDetailResponse> toResponseList(List<BookingDetail> details);

  default Integer tourTicketId(final TourTicket tourTicket) {
    return Optional.ofNullable(tourTicket).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "booking", ignore = true)
  @Mapping(target = "tourTicket", ignore = true)
  @Mapping(target = "unitPrice", ignore = true)
  @Mapping(target = "surchargeAmount", ignore = true)
  void updateEntity(
      BookingDetailUpdateRequest request,
      @MappingTarget BookingDetailEntity entity);
}
