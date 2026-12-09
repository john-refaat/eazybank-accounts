package com.eazybytes.accounts.service.clients;

import com.eazybytes.accounts.dto.CardDTO;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * Author: john
 * Date: 12/8/26
 */
@HttpExchange("/api/v1/cards")
public interface CardsClient {

    @GetExchange
    CardDTO fetchCardsDetails(@RequestParam String phoneNumber);

}
