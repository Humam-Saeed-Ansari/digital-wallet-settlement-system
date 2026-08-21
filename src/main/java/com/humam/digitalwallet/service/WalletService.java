package com.humam.digitalwallet.service;

import com.humam.digitalwallet.dto.response.WalletResponse;
import com.humam.digitalwallet.entity.Wallet;

public interface WalletService {

    WalletResponse getWalletByUserId(Long userId);

}
