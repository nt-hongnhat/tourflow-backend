package com.nthn.tourflowbackend.modules.profile.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import com.nthn.tourflowbackend.modules.inventory.model.TourTicket;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import com.nthn.tourflowbackend.modules.profile.model.AgencyEmployee;
import jakarta.persistence.*;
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
@Table(name = "agency")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class AgencyEntity extends BaseAuditEntity<Integer> implements Agency {

  @Column(name = "active", nullable = false)
  private Boolean active;

  @OneToMany(mappedBy = "agency", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<AgencyEmployeeEntity> agencyEmployees = new ArrayList<>();

  @Column(name = "address", length = 255)
  private String address;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "name", length = 100, nullable = false)
  private String name;

  @Column(name = "phone", length = 20)
  private String phone;

  @OneToMany(mappedBy = "agency", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<TourTicketEntity> tourTickets = new ArrayList<>();

  @Override
  @SuppressWarnings("unchecked")
  public List<AgencyEmployee> getAgencyEmployees() {
    return (List<AgencyEmployee>) (List<?>) agencyEmployees;
  }

  @Override
  public Agency setAgencyEmployees(final List<AgencyEmployee> agencyEmployees) {
    this.agencyEmployees =
        agencyEmployees == null
            ? new ArrayList<>()
            : agencyEmployees.stream()
                .map(AgencyEmployeeEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<TourTicket> getTourTickets() {
    return (List<TourTicket>) (List<?>) tourTickets;
  }

  @Override
  public Agency setTourTickets(final List<TourTicket> tourTickets) {
    this.tourTickets =
        tourTickets == null
            ? new ArrayList<>()
            : tourTickets.stream()
                .map(TourTicketEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }
}
