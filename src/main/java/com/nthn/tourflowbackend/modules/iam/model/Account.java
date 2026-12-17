package com.nthn.tourflowbackend.modules.iam.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.content.model.Comment;
import com.nthn.tourflowbackend.modules.content.model.Feedback;
import java.util.List;

public interface Account extends CustomAuditable<Integer> {

  List<AccountRole> getAccountRoles();

  Account setAccountRoles(List<AccountRole> accountRoles);

  String getAvatarUrl();

  Account setAvatarUrl(String avatarUrl);

  String getEmail();

  Account setEmail(String email);

  List<Comment> getComments();

  Account setComments(List<Comment> comments);

  List<Feedback> getFeedbacks();

  Account setFeedbacks(List<Feedback> feedbacks);

  String getPasswordHash();

  Account setPasswordHash(String passwordHash);

  String getUsername();

  Account setUsername(String username);
}
