package com.nthn.tourflowbackend.modules.profile.service.impl;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nthn.tourflowbackend.common.exception.ConflictException;
import com.nthn.tourflowbackend.common.exception.ForbiddenOperationException;
import com.nthn.tourflowbackend.common.exception.ResourceNotFoundException;
import com.nthn.tourflowbackend.modules.iam.entity.AccountEntity;
import com.nthn.tourflowbackend.modules.iam.repository.AccountRepository;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerCreateRequest;
import com.nthn.tourflowbackend.modules.profile.dto.CustomerUpdateRequest;
import com.nthn.tourflowbackend.modules.profile.entity.CustomerEntity;
import com.nthn.tourflowbackend.modules.profile.mapper.CustomerMapper;
import com.nthn.tourflowbackend.modules.profile.repository.CustomerRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

  @Mock private AccountRepository accountRepository;
  @Mock private CustomerMapper customerMapper;
  @Mock private CustomerRepository customerRepository;

  private CustomerServiceImpl service;

  @Test
  void createCustomerRejectsDuplicateAccountMappingIncludingDeletedRows() {
    final AccountEntity account = new AccountEntity().setId(7);
    when(accountRepository.findById(7)).thenReturn(Optional.of(account));
    when(customerRepository.existsByAccountIdOnAnotherRowIncludingDeleted(
            7, null))
        .thenReturn(true);

    assertThrows(
        ConflictException.class,
        () -> service.createCustomer(customerRequest(7)));

    verify(customerRepository, never())
        .save(org.mockito.ArgumentMatchers.any());
  }

  @Test
  void createCustomerRejectsMissingAccount() {
    when(accountRepository.findById(6)).thenReturn(Optional.empty());

    assertThrows(
        ResourceNotFoundException.class,
        () -> service.createCustomer(customerRequest(6)));

    verify(customerRepository, never())
        .save(org.mockito.ArgumentMatchers.any());
  }

  @Test
  void deleteCustomerMarksEntityDeletedAndSavesInsteadOfHardDeleting() {
    final CustomerEntity customer = new CustomerEntity().setId(21);
    when(customerRepository.findById(21)).thenReturn(Optional.of(customer));
    when(customerRepository.save(customer)).thenReturn(customer);

    service.deleteCustomer(21);

    assertTrue(customer.isDeleted());
    assertNotNull(customer.getLastModifiedDate().orElse(null));
    verify(customerRepository).save(customer);
    verify(customerRepository, never()).deleteById(21);
  }

  @BeforeEach
  void setUp() {
    service =
        new CustomerServiceImpl(
            accountRepository, customerMapper, customerRepository);
  }

  @Test
  void updateOwnCustomerRejectsAccountOwnershipChange() {
    final CustomerUpdateRequest request =
        new CustomerUpdateRequest(
            8, "Customer", null, null, null, null, null, true);

    assertThrows(
        ForbiddenOperationException.class,
        () -> service.updateOwnCustomer(7, request));

    verify(customerRepository, never()).findByAccountId(7);
  }

  private static CustomerCreateRequest customerRequest(
      final Integer accountId) {
    return new CustomerCreateRequest(
        accountId, "Customer", null, null, null, null, null, true);
  }
}
