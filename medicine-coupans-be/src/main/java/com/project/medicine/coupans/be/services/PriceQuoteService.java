package com.project.medicine.coupans.be.services;

import com.project.medicine.coupans.be.models.requestDTOs.QuoteRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.QuoteResponseDTO;

public interface PriceQuoteService {

    QuoteResponseDTO getQuote(QuoteRequestDTO quoteDTO);
}