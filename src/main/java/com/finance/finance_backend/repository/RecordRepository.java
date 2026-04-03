package com.finance.finance_backend.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.finance.finance_backend.model.FinancialRecord;


public interface RecordRepository extends JpaRepository<FinancialRecord, Long>{
	@Query("SELECT SUM(r.amount) FROM FinancialRecord r WHERE r.type = 'income'")
	Double getTotalIncome();

	@Query("SELECT SUM(r.amount) FROM FinancialRecord r WHERE r.type = 'expense'")
	Double getTotalExpense();	
	@Query("SELECT r.category, SUM(r.amount) FROM FinancialRecord r GROUP BY r.category")
	List<Object[]> getCategorySummary();
}
