package com.nthn.tourflowbackend.modules.iam.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.content.entity.CommentEntity;
import com.nthn.tourflowbackend.modules.content.entity.FeedbackEntity;
import com.nthn.tourflowbackend.modules.content.model.Comment;
import com.nthn.tourflowbackend.modules.content.model.Feedback;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.iam.model.AccountRole;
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
@Table(name = "account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class AccountEntity extends BaseAuditEntity<Integer> implements Account {

  private String avatarUrl;

  @OneToMany(mappedBy = "account", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<AccountRoleEntity> accountRoles = new ArrayList<>();

  @OneToMany(mappedBy = "account", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<CommentEntity> comments = new ArrayList<>();

  private String email;

  @OneToMany(mappedBy = "account", fetch = FetchType.LAZY)
  @JsonIgnore
  @ToString.Exclude
  @Builder.Default
  private List<FeedbackEntity> feedbacks = new ArrayList<>();

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  private String passwordHash;

  private String username;

  @Override
  @SuppressWarnings("unchecked")
  public List<AccountRole> getAccountRoles() {
    return (List<AccountRole>) (List<?>) accountRoles;
  }

  @Override
  public Account setAccountRoles(final List<AccountRole> accountRoles) {
    this.accountRoles =
        accountRoles == null
            ? new ArrayList<>()
            : accountRoles.stream()
                .map(AccountRoleEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<Comment> getComments() {
    return (List<Comment>) (List<?>) comments;
  }

  @Override
  public Account setComments(final List<Comment> comments) {
    this.comments =
        comments == null
            ? new ArrayList<>()
            : comments.stream()
                .map(CommentEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }

  @Override
  @SuppressWarnings("unchecked")
  public List<Feedback> getFeedbacks() {
    return (List<Feedback>) (List<?>) feedbacks;
  }

  @Override
  public Account setFeedbacks(final List<Feedback> feedbacks) {
    this.feedbacks =
        feedbacks == null
            ? new ArrayList<>()
            : feedbacks.stream()
                .map(FeedbackEntity.class::cast)
                .collect(Collectors.toCollection(ArrayList::new));
    return this;
  }
}
