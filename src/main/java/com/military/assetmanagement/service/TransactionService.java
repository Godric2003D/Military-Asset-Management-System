package com.military.assetmanagement.service;

import com.military.assetmanagement.entity.*;
import com.military.assetmanagement.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public Transaction logTransaction(String type, Equipment equipment,
                                      Base source, Base dest, int qty,
                                      double unitCost, double totalCost,
                                      double movementFee, String officer,
                                      String remarks) {

        Transaction tx = new Transaction(type, equipment, source, dest,
                qty, unitCost, totalCost,
                movementFee, officer, remarks);
        return transactionRepository.save(tx);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
