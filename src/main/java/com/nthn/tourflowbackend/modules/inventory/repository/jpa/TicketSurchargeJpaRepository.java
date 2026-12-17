package com.nthn.tourflowbackend.modules.inventory.repository.jpa;

import com.nthn.tourflowbackend.modules.inventory.entity.TicketSurchargeEntity;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurchargeId;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketSurchargeJpaRepository
    extends JpaRepository<TicketSurchargeEntity, TicketSurchargeId> {

  List<TicketSurchargeEntity> findAllBySurcharge_Id(Integer surchargeId);

  List<TicketSurchargeEntity> findAllByTourTicket_Id(Integer tourTicketId);
}
