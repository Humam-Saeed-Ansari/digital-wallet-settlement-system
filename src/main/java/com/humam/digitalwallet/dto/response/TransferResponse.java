package com.humam.digitalwallet.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransferResponse {

    private Long transactionId;
    private Long senderWalletId;
    private Long receiverWalletId;
    private BigDecimal amount;
    private String status;
    private LocalDateTime createdAt;
    private String message;

}
