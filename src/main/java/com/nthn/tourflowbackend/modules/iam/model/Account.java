package com.nthn.tourflowbackend.modules.iam.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;

public interface Account extends CustomAuditable<Integer> {

  String getAvatarUrl();

  Account setAvatarUrl(String avatarUrl);

  String getEmail();

  Account setEmail(String email);

  String getPasswordHash();

  Account setPasswordHash(String passwordHash);

  String getUsername();

  Account setUsername(String username);
}
