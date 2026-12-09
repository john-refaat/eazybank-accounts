package com.eazybytes.accounts.service.impl;

import com.eazybytes.accounts.dto.*;
import com.eazybytes.accounts.service.AccountService;
import com.eazybytes.accounts.service.CustomerService;
import com.eazybytes.accounts.service.clients.CardsClient;
import com.eazybytes.accounts.service.clients.LoansClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Author: john
 * Date: 12/8/26
 */
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService  {

    private final AccountService accountService;
    private final LoansClient loansClient;
    private final CardsClient cardsClient;

    @Override
    public CustomerDetailsDTO getCustomerDetails(String phoneNumber) {
        CustomerDto account = accountService.getAccount(phoneNumber);
        LoanDTO loansDTO = loansClient.fetchLoanDetails(phoneNumber);
        CardDTO cardsDTO = cardsClient.fetchCardsDetails(phoneNumber);

        return CustomerDetailsDTO.builder()
                .name(account.getName())
                .phoneNumber(account.getPhoneNumber())
                .email(account.getEmail())
                .account(account.getAccount())
                .loan(loansDTO)
                .card(cardsDTO)
                .build();
    }
}
