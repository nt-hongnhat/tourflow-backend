package com.nthn.tourflowbackend.modules.booking.mapper;

import com.nthn.tourflowbackend.modules.booking.dto.BookingCreateRequest;
import com.nthn.tourflowbackend.modules.booking.dto.BookingResponse;
import com.nthn.tourflowbackend.modules.booking.dto.BookingUpdateRequest;
import com.nthn.tourflowbackend.modules.booking.entity.BookingEntity;
import com.nthn.tourflowbackend.modules.booking.model.Booking;
import com.nthn.tourflowbackend.modules.booking.model.BookingDetail;
import com.nthn.tourflowbackend.modules.profile.model.Customer;
import java.util.List;
import org.mapstruct.*;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    uses = BookingDetailMapper.class,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BookingMapper {

  default Integer customerId(final Customer customer) {
    return null == customer ? null : customer.getId();
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "customer", ignore = true)
  BookingEntity toEntity(BookingCreateRequest request);

  @Mapping(target = "id", source = "booking.id")
  @Mapping(
      target = "customerId",
      expression = "java(customerId(booking.getCustomer()))")
  @Mapping(target = "bookingDate", source = "booking.bookingDate")
  @Mapping(target = "note", source = "booking.note")
  @Mapping(target = "paymentStatus", source = "booking.paymentStatus")
  @Mapping(target = "items", source = "items")
  @Mapping(
      target = "createdAt",
      expression = "java(booking.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(booking.getLastModifiedDate().orElse(null))")
  BookingResponse toResponse(Booking booking, List<BookingDetail> items);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "customer", ignore = true)
  void updateEntity(
      BookingUpdateRequest request, @MappingTarget BookingEntity entity);
}
