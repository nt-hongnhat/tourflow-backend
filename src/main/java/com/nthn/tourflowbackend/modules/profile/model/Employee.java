package com.nthn.tourflowbackend.modules.profile.model;

import com.nthn.tourflowbackend.common.audit.CustomAuditable;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import java.time.LocalDate;
import java.util.List;

public interface Employee extends CustomAuditable<Integer> {

  Account getAccount();

  Employee setAccount(Account account);

  Boolean getActive();

  Employee setActive(Boolean active);

  String getAddress();

  Employee setAddress(String address);

  LocalDate getBirthDate();

  Employee setBirthDate(LocalDate birthDate);

  String getFullName();

  Employee setFullName(String fullName);

  String getGender();

  Employee setGender(String gender);

  String getIdCard();

  Employee setIdCard(String idCard);

  List<AgencyEmployee> getAgencyEmployees();

  Employee setAgencyEmployees(List<AgencyEmployee> agencyEmployees);

  String getPhone();

  Employee setPhone(String phone);
}
