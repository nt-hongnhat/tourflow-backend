package com.nthn.tourflowbackend.modules.inventory.mapper;

import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TicketSurchargeUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.entity.TicketSurchargeEntity;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurcharge;
import java.util.List;
import org.mapstruct.*;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TicketSurchargeMapper {

  @Mapping(target = "tourTicket", ignore = true)
  @Mapping(target = "surcharge", ignore = true)
  @Mapping(
      target = "id",
      expression =
          "java(new com.nthn.tourflowbackend.modules.inventory.model.TicketSurchargeId(request.tourTicketId(), request.surchargeId()))")
  TicketSurchargeEntity toEntity(TicketSurchargeCreateRequest request);

  @Mapping(
      target = "tourTicketId",
      expression =
          "java(ticketSurcharge.getId() == null ? null : ticketSurcharge.getId().tourTicketId())")
  @Mapping(
      target = "surchargeId",
      expression =
          "java(ticketSurcharge.getId() == null ? null : ticketSurcharge.getId().surchargeId())")
  @Mapping(
      target = "createdAt",
      expression = "java(ticketSurcharge.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(ticketSurcharge.getLastModifiedDate().orElse(null))")
  TicketSurchargeResponse toResponse(TicketSurcharge ticketSurcharge);

  List<TicketSurchargeResponse> toResponseList(
      List<TicketSurcharge> ticketSurcharges);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "tourTicket", ignore = true)
  @Mapping(target = "surcharge", ignore = true)
  void updateEntity(
      TicketSurchargeUpdateRequest request,
      @MappingTarget TicketSurchargeEntity entity);
}
