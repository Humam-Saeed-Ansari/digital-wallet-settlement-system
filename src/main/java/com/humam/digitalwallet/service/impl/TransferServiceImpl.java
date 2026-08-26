package com.humam.digitalwallet.service.impl;

import com.humam.digitalwallet.dto.request.TransferRequest;
import com.humam.digitalwallet.dto.response.TransferResponse;
import com.humam.digitalwallet.entity.Transaction;
import com.humam.digitalwallet.entity.Wallet;
import com.humam.digitalwallet.enums.TransactionStatus;
import com.humam.digitalwallet.exception.InsufficientBalanceException;
import com.humam.digitalwallet.exception.InvalidTransferException;
import com.humam.digitalwallet.exception.WalletNotFoundException;
import com.humam.digitalwallet.repository.TransactionRepository;
import com.humam.digitalwallet.repository.WalletRepository;
import com.humam.digitalwallet.service.TransferService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class TransferServiceImpl implements TransferService {

    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    public TransferServiceImpl(
            WalletRepository walletRepository,
            TransactionRepository transactionRepository){
        this.walletRepository=walletRepository;
        this.transactionRepository=transactionRepository;
    }

    @Override
    @Transactional
    public TransferResponse transferMoney(
            String senderEmail,
            TransferRequest transferRequest){

        Wallet senderWallet= walletRepository.findByWalletUserEmail(senderEmail)
                .orElseThrow(()->
                        new WalletNotFoundException("Sender wallet not found")
                );

        Wallet receiverWallet= walletRepository
                .findById(transferRequest.getReceiverWalletId())
                .orElseThrow(()->
                        new WalletNotFoundException("Receiver wallet not found")
                );

        if(senderWallet.getId().equals(receiverWallet.getId())){
            throw new InvalidTransferException("Cannot transfer money to the same wallet");
        }

        if(senderWallet.getBalance().compareTo(transferRequest.getAmount())<0){
            throw new InsufficientBalanceException("Insufficient wallet balance");
        }

        senderWallet.setBalance(
                senderWallet.getBalance().subtract(transferRequest.getAmount())
        );

        receiverWallet.setBalance(
                receiverWallet.getBalance().add(transferRequest.getAmount())
        );

        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        Transaction transaction= Transaction.builder()
                .senderWallet(senderWallet)
                .receiverWallet(receiverWallet)
                .amount(transferRequest.getAmount())
                .status(TransactionStatus.SUCCESS)
                .build();

        Transaction savedTransaction = transactionRepository.save(transaction);

        return TransferResponse.builder()
                .transactionId(savedTransaction.getId())
                .senderWalletId(senderWallet.getId())
                .receiverWalletId(receiverWallet.getId())
                .amount(savedTransaction.getAmount())
                .status(savedTransaction.getStatus().name())
                .createdAt(savedTransaction.getCreatedAt())
                .message("Money transferred successfully")
                .build();

    }

}




