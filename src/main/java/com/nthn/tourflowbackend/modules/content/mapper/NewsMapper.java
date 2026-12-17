package com.nthn.tourflowbackend.modules.content.mapper;

import com.nthn.tourflowbackend.modules.content.dto.NewsCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.NewsResponse;
import com.nthn.tourflowbackend.modules.content.dto.NewsUpdateRequest;
import com.nthn.tourflowbackend.modules.content.entity.NewsEntity;
import com.nthn.tourflowbackend.modules.content.model.News;
import com.nthn.tourflowbackend.modules.tour.model.TourGroup;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NewsMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "tourGroup", ignore = true)
  @Mapping(target = "views", constant = "0")
  @Mapping(target = "likes", constant = "0")
  NewsEntity toEntity(NewsCreateRequest request);

  @Mapping(
      target = "tourGroupId",
      expression = "java(tourGroupId(news.getTourGroup()))")
  @Mapping(
      target = "createdAt",
      expression = "java(news.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(news.getLastModifiedDate().orElse(null))")
  NewsResponse toResponse(News news);

  List<NewsResponse> toResponseList(List<News> news);

  default Integer tourGroupId(final TourGroup tourGroup) {
    return Optional.ofNullable(tourGroup).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "tourGroup", ignore = true)
  @Mapping(target = "views", ignore = true)
  @Mapping(target = "likes", ignore = true)
  void updateEntity(
      NewsUpdateRequest request, @MappingTarget NewsEntity entity);
}
