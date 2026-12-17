package com.nthn.tourflowbackend.modules.inventory.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.inventory.model.Surcharge;
import com.nthn.tourflowbackend.modules.inventory.model.TicketSurcharge;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "surcharge")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class SurchargeEntity extends BaseAuditEntity<Integer>
    implements Surcharge {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "name", length = 100, nullable = false)
  private String name;

  @OneToMany(mappedBy = "surcharge", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TicketSurchargeEntity> ticketSurcharges = new ArrayList<>();

  @Column(name = "value", precision = 18, scale = 2, nullable = false)
  private BigDecimal value;

  @Override
  @SuppressWarnings("unchecked")
  public List<TicketSurcharge> getTicketSurcharges() {
    return (List<TicketSurcharge>) (List<?>) ticketSurcharges;
  }

  @Override
  public Surcharge setTicketSurcharges(
      final List<TicketSurcharge> ticketSurcharges) {
    this.ticketSurcharges =
        ticketSurcharges == null
            ? new ArrayList<>()
            : ticketSurcharges.stream()
                .map(TicketSurchargeEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }
}
