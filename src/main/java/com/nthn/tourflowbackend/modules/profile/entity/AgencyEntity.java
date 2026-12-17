package com.nthn.tourflowbackend.modules.profile.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.inventory.entity.TourTicketEntity;
import com.nthn.tourflowbackend.modules.profile.model.Agency;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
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
}
