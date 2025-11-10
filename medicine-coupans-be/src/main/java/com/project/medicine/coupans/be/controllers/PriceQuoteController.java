package com.project.medicine.coupans.be.controllers;

import com.project.medicine.coupans.be.models.generic.ApiResponse;
import com.project.medicine.coupans.be.models.requestDTOs.QuoteRequestDTO;
import com.project.medicine.coupans.be.services.PriceQuoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/quotes")
@RequiredArgsConstructor
public class PriceQuoteController {

    private final PriceQuoteService priceQuoteService;


    @PostMapping()
    public ResponseEntity<?> getQuote(@RequestBody QuoteRequestDTO quoteDTO) {

        var data = priceQuoteService.getQuote(quoteDTO);

        var response = ApiResponse.success(data, HttpStatus.OK, "Record fetched successfully");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
