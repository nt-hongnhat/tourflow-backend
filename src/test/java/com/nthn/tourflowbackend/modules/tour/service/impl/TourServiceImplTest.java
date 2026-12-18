package com.nthn.tourflowbackend.modules.tour.service.impl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.InvalidStateException;
import com.nthn.tourflowbackend.modules.content.repository.FeedbackRepository;
import com.nthn.tourflowbackend.modules.inventory.repository.TourDepartureRepository;
import com.nthn.tourflowbackend.modules.location.repository.PlaceRepository;
import com.nthn.tourflowbackend.modules.tour.dto.TourCreateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourDestinationEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.mapper.TourMapper;
import com.nthn.tourflowbackend.modules.tour.repository.TourDestinationRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourGroupRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourImageRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourScheduleRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TourServiceImplTest {

  @Mock private FeedbackRepository feedbackRepository;
  @Mock private PlaceRepository placeRepository;
  private TourServiceImpl service;
  @Mock private TourDepartureRepository tourDepartureRepository;
  @Mock private TourDestinationRepository tourDestinationRepository;
  @Mock private TourGroupRepository tourGroupRepository;
  @Mock private TourImageRepository tourImageRepository;
  @Mock private TourMapper tourMapper;
  @Mock private TourRepository tourRepository;
  @Mock private TourScheduleRepository tourScheduleRepository;

  @Test
  void createTourRejectsInvalidDurationBeforeResolvingReferences() {
    final TourCreateRequest request =
        new TourCreateRequest(3, null, null, "Tour", 0, 0, null, null, true);

    assertThrows(
        InvalidStateException.class, () -> service.createTour(request));

    verify(tourGroupRepository, never()).findById(3);
  }

  @Test
  void deleteTourRejectsActiveDestinationReferences() {
    final TourEntity tour = new TourEntity().setId(19);
    when(tourRepository.findById(19)).thenReturn(Optional.of(tour));
    when(tourDestinationRepository.findAllByTourIdOrderByVisitOrder(19))
        .thenReturn(List.of(new TourDestinationEntity()));

    assertThrows(ConflictException.class, () -> service.deleteTour(19));

    assertFalse(tour.isDeleted());
    verify(tourRepository, never()).save(tour);
  }

  @BeforeEach
  void setUp() {
    service =
        new TourServiceImpl(
            feedbackRepository,
            placeRepository,
            tourDepartureRepository,
            tourDestinationRepository,
            tourGroupRepository,
            tourImageRepository,
            tourMapper,
            tourRepository,
            tourScheduleRepository);
  }
}
