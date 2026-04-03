package com.finance.finance_backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.finance.finance_backend.model.FinancialRecord;
import com.finance.finance_backend.repository.RecordRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RecordService {

    private final RecordRepository recordRepository;

    public FinancialRecord createRecord(FinancialRecord record) {
        return recordRepository.save(record);
    }

    public List<FinancialRecord> getAllRecords() {
        return recordRepository.findAll();
    }

    public void deleteRecord(Long id) {
        recordRepository.deleteById(id);
    }
    public Double getTotalIncome() {
        Double income = recordRepository.getTotalIncome();
        return income != null ? income : 0;
    }

    public Double getTotalExpense() {
        Double expense = recordRepository.getTotalExpense();
        return expense != null ? expense : 0;
    }

    public Double getBalance() {
        Double income = getTotalIncome() != null ? getTotalIncome() : 0;
        Double expense = getTotalExpense() != null ? getTotalExpense() : 0;
        return income - expense;
    }
    public Map<String, Double> getCategorySummary() {

        List<Object[]> data = recordRepository.getCategorySummary();
        Map<String, Double> result = new HashMap<>();

        for (Object[] row : data) {
            String category = (String) row[0];
            Double amount = (Double) row[1];
            result.put(category, amount);
        }

        return result;
    }
  
}
