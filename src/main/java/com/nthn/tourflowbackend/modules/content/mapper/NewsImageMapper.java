package com.nthn.tourflowbackend.modules.content.mapper;

import com.nthn.tourflowbackend.modules.content.dto.NewsImageCreateRequest;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageResponse;
import com.nthn.tourflowbackend.modules.content.dto.NewsImageUpdateRequest;
import com.nthn.tourflowbackend.modules.content.entity.NewsImageEntity;
import com.nthn.tourflowbackend.modules.content.model.News;
import com.nthn.tourflowbackend.modules.content.model.NewsImage;
import java.util.List;
import java.util.Optional;
import org.mapstruct.*;
import org.springframework.data.domain.Persistable;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NewsImageMapper {

  default Integer newsId(final News news) {
    return Optional.ofNullable(news).map(Persistable::getId).orElse(null);
  }

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "news", ignore = true)
  NewsImageEntity toEntity(NewsImageCreateRequest request);

  @Mapping(target = "newsId", expression = "java(newsId(newsImage.getNews()))")
  @Mapping(
      target = "createdAt",
      expression = "java(newsImage.getCreatedDate().orElse(null))")
  @Mapping(
      target = "lastModifiedAt",
      expression = "java(newsImage.getLastModifiedDate().orElse(null))")
  NewsImageResponse toResponse(NewsImage newsImage);

  List<NewsImageResponse> toResponseList(List<NewsImage> newsImages);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "news", ignore = true)
  void updateEntity(
      NewsImageUpdateRequest request, @MappingTarget NewsImageEntity entity);
}
