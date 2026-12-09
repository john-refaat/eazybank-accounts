package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.CustomerDetailsDTO;

public interface CustomerService {

    CustomerDetailsDTO getCustomerDetails(String phoneNumber);
}
