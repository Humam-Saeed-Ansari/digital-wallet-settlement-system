package com.humam.digitalwallet.controller;

import com.humam.digitalwallet.dto.request.TransferRequest;
import com.humam.digitalwallet.dto.response.TransferResponse;
import com.humam.digitalwallet.service.TransferService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransferService transferService;

    public TransactionController(TransferService transferService){
        this.transferService=transferService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> transferMoney(
            @Valid @RequestBody TransferRequest transferRequest,
            Authentication authentication){
        String senderEmail= authentication.getName();

        return ResponseEntity.ok(
                transferService.transferMoney(
                        senderEmail,
                        transferRequest
                )
        );
    }

}
