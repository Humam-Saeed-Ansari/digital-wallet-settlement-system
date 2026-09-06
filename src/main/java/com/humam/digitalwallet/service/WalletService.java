package com.humam.digitalwallet.service;

import com.humam.digitalwallet.dto.response.WalletResponse;

public interface WalletService {

    WalletResponse getWalletByUserId(Long userId);

}
