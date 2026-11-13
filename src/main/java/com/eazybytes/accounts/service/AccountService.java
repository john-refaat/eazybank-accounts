package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.AccountDto;
import com.eazybytes.accounts.dto.CustomerDto;

public interface AccountService {

    AccountDto createAccount(CustomerDto customerDto);

    CustomerDto getAccount(String phoneNumber);

    AccountDto getAccountByNumber(Long accountNumber);

    void updateAccount(Long accountNumber, CustomerDto customerDto);

    void deleteAccount(String phoneNumber);
}
