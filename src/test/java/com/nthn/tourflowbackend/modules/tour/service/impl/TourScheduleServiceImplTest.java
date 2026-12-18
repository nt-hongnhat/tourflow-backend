package com.nthn.tourflowbackend.modules.tour.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.modules.tour.dto.TourScheduleCreateRequest;
import com.nthn.tourflowbackend.modules.tour.entity.TourEntity;
import com.nthn.tourflowbackend.modules.tour.entity.TourScheduleEntity;
import com.nthn.tourflowbackend.modules.tour.mapper.TourScheduleMapper;
import com.nthn.tourflowbackend.modules.tour.repository.TourRepository;
import com.nthn.tourflowbackend.modules.tour.repository.TourScheduleRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TourScheduleServiceImplTest {

  private TourScheduleServiceImpl service;
  @Mock private TourRepository tourRepository;
  @Mock private TourScheduleMapper tourScheduleMapper;
  @Mock private TourScheduleRepository tourScheduleRepository;

  @Test
  void createScheduleRejectsDuplicateDayNumber() {
    final TourEntity tour = new TourEntity().setId(4).setDays(3);
    when(tourRepository.findById(4)).thenReturn(Optional.of(tour));
    when(tourScheduleRepository.existsByTourIdAndDayNumber(4, 2))
        .thenReturn(true);
    final TourScheduleCreateRequest request =
        new TourScheduleCreateRequest(4, 2, "Day two", null);

    assertThrows(
        ConflictException.class, () -> service.createTourSchedule(request));

    verify(tourScheduleRepository, never())
        .save(org.mockito.ArgumentMatchers.any());
  }

  @Test
  void deleteScheduleSoftDeletesAndSavesInsteadOfHardDeleting() {
    final TourScheduleEntity schedule = new TourScheduleEntity().setId(15);
    when(tourScheduleRepository.findById(15)).thenReturn(Optional.of(schedule));
    when(tourScheduleRepository.save(schedule)).thenReturn(schedule);

    service.deleteTourSchedule(15);

    assertTrue(schedule.isDeleted());
    verify(tourScheduleRepository).save(schedule);
    verify(tourScheduleRepository, never()).deleteById(15);
  }

  @BeforeEach
  void setUp() {
    service =
        new TourScheduleServiceImpl(
            tourRepository, tourScheduleMapper, tourScheduleRepository);
  }
}
