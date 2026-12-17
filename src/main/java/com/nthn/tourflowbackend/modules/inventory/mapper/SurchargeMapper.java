package com.nthn.tourflowbackend.modules.inventory.mapper;

import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeCreateRequest;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeResponse;
import com.nthn.tourflowbackend.modules.inventory.dto.SurchargeUpdateRequest;
import com.nthn.tourflowbackend.modules.inventory.entity.SurchargeEntity;
import com.nthn.tourflowbackend.modules.inventory.model.Surcharge;
import java.util.List;
import org.mapstruct.*;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SurchargeMapper {

  @Mapping(target = "id", ignore = true)
  SurchargeEntity toEntity(SurchargeCreateRequest request);

  @Mapping(
      target = "createdAt",
      expression = "java(surcharge.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(surcharge.getLastModifiedDate().orElse(null))")
  SurchargeResponse toResponse(Surcharge surcharge);

  List<SurchargeResponse> toResponseList(List<Surcharge> surcharges);

  @Mapping(target = "id", ignore = true)
  void updateEntity(
      SurchargeUpdateRequest request, @MappingTarget SurchargeEntity entity);
}
