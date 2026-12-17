package com.nthn.tourflowbackend.modules.inventory.mapper;

import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.TourTicketUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import com.nthn.tourflowbackend.modules.inventory.model.TourDeparture;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TourTicketMapper {

  default Integer agencyId(final Agency agency) {
    return Optional.ofNullable(agency).map(Persistable::getId).orElse(null);
  }

  default Integer departureId(final TourDeparture departure) {
    return Optional.ofNullable(departure).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "departure", ignore = true)
  @Mapping(target = "agency", ignore = true)
  TourTicketEntity toEntity(TourTicketCreateRequest request);

  @Mapping(
      target = "departureId",
      expression = "java(departureId(ticket.getDeparture()))")
  @Mapping(
      target = "agencyId",
      expression = "java(agencyId(ticket.getAgency()))")
  @Mapping(
      target = "createdAt",
      expression = "java(ticket.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(ticket.getLastModifiedDate().orElse(null))")
  TourTicketResponse toResponse(TourTicket ticket);

  List<TourTicketResponse> toResponseList(List<TourTicket> tickets);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "departure", ignore = true)
  @Mapping(target = "agency", ignore = true)
  void updateEntity(
      TourTicketUpdateRequest request, @MappingTarget TourTicketEntity entity);
}
