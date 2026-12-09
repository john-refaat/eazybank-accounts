package com.eazybytes.accounts.service.clients;

import com.eazybytes.accounts.dto.LoanDTO;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * Author: john
 * Date: 12/8/26
 */
@HttpExchange("/api/v1/loans")
public interface LoansClient {

    @GetExchange(accept = MediaType.APPLICATION_JSON_VALUE)
    LoanDTO fetchLoanDetails(@RequestParam("phoneNumber") String phoneNumber);
}
