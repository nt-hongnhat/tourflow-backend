package com.nthn.tourflowbackend.common.audit;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.iam.model.Account;
import com.nthn.tourflowbackend.modules.location.entity.ProvinceEntity;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.AuditorAware;

@ExtendWith(MockitoExtension.class)
class CustomAuditingEntityListenerTest {

  @Mock private AuditorAware<Account> accountAuditorAware;

  @Test
  void updateCallbackPersistsDeletionMetadataForFlaggedEntity() {
    final AccountEntity auditor = new AccountEntity().setId(17);
    final ProvinceEntity province = new ProvinceEntity().setId(8);
    province.setDeleted(true);
    assertTrue(province.getDeletedDate().isEmpty());
    assertNotNull(province.getLastModifiedDate().orElse(null));
    when(accountAuditorAware.getCurrentAuditor())
        .thenReturn(Optional.of(auditor));
    final CustomAuditingEntityListener listener =
        new CustomAuditingEntityListener(accountAuditorAware);

    listener.setUpdatedOn(province);

    assertTrue(province.isDeleted());
    assertNotNull(province.getDeletedDate().orElse(null));
    assertSame(auditor, province.getDeletedBy().orElseThrow());
  }

  @Test
  void updateCallbackSetsDeletionTimestampForFlaggedEntity() {
    final ProvinceEntity province = new ProvinceEntity().setId(9);
    province.setDeleted(true);
    when(accountAuditorAware.getCurrentAuditor()).thenReturn(Optional.empty());
    final CustomAuditingEntityListener listener =
        new CustomAuditingEntityListener(accountAuditorAware);

    listener.setUpdatedOn(province);

    assertNotNull(province.getDeletedDate().orElse(null));
  }
}
