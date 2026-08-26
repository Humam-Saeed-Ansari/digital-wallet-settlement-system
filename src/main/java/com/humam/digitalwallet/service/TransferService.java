package com.humam.digitalwallet.service;

import com.humam.digitalwallet.dto.request.TransferRequest;
import com.humam.digitalwallet.dto.response.TransferResponse;

public interface TransferService {

    TransferResponse transferMoney(
            String senderEmail,
            TransferRequest transferRequest
    );

}
