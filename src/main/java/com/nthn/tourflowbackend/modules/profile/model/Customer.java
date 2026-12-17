package com.nthn.tourflowbackend.modules.profile.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.iam.model.Account;

public interface Customer extends CustomAuditable<Integer> {

  Account getAccount();

  Customer setAccount(Account account);

  Boolean getActive();

  Customer setActive(Boolean active);

  String getAddress();

  Customer setAddress(String address);

  String getFullName();

  Customer setFullName(String fullName);

  String getGender();

  Customer setGender(String gender);

  String getIdCard();

  Customer setIdCard(String idCard);

  String getNationality();

  Customer setNationality(String nationality);

  String getPhone();

  Customer setPhone(String phone);
}
