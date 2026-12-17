package com.nthn.tourflowbackend.modules.content.entity;

import com.nthn.tourflowbackend.common.audit.BaseAuditEntity;
import com.nthn.tourflowbackend.modules.content.model.Comment;
import com.nthn.tourflowbackend.modules.content.model.News;
import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "comment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Accessors(chain = true)
public class CommentEntity extends BaseAuditEntity<Integer> implements Comment {

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "account_id", nullable = false)
  private AccountEntity account;

  @Column(name = "content", columnDefinition = "TEXT", nullable = false)
  private String content;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "news_id", nullable = false)
  private NewsEntity news;

  @Column(name = "rating", precision = 2, scale = 1)
  private BigDecimal rating;

  @Override
  public Comment setAccount(final Account account) {
    this.account = (AccountEntity) account;
    return this;
  }

  @Override
  public Comment setNews(final News news) {
    this.news = (NewsEntity) news;
    return this;
  }
}
