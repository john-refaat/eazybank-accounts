package com.eazybytes.accounts.controller;

import com.eazybytes.accounts.dto.CustomerDetailsDTO;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.service.AccountService;
import com.eazybytes.accounts.service.CustomerService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author: john
 * Date: 11/10/26
 */
@Tag(
        name = "CRUD REST API for Customers",
        description = "CRUD REST API for Customers for Eazy Bank"
)
@RestController
@RequestMapping("/api/v1/customer")
@Validated
@RequiredArgsConstructor
public class CustomerController {

    private final AccountService accountService;
    private final CustomerService customerService;

    @GetMapping("/{phoneNumber}/account")
    public CustomerDto getCustomerAccount(@Pattern(regexp = "^\\d{10}$", message = "Invalid phone number format")
                                  @PathVariable String phoneNumber) {
        return accountService.getAccount(phoneNumber);
    }

    @GetMapping("/{phoneNumber}/details")
    public CustomerDetailsDTO getCustomerDetails(@Pattern(regexp = "^\\d{10}$", message = "Invalid phone number format")
                                  @PathVariable String phoneNumber) {
        return customerService.getCustomerDetails(phoneNumber);
    }

}
