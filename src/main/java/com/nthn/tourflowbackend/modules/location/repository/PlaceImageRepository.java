package com.nthn.tourflowbackend.modules.location.repository;

import com.nthn.tourflowbackend.modules.location.model.PlaceImage;
import java.util.List;
import java.util.Optional;

public interface PlaceImageRepository {

  void deleteById(Integer id);

  List<PlaceImage> findAllByPlaceIdOrderBySortOrder(Integer placeId);

  Optional<PlaceImage> findById(Integer id);

  PlaceImage save(PlaceImage placeImage);
}
