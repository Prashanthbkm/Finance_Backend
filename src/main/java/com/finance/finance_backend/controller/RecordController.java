package com.finance.finance_backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.finance.finance_backend.model.FinancialRecord;
import com.finance.finance_backend.model.Role;
import com.finance.finance_backend.service.RecordService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/records")
@RequiredArgsConstructor
public class RecordController {

    private final RecordService recordService;

    // 🔐 Helper method to validate role
    private Role getRole(String role) {
        try {
            return Role.valueOf(role.toUpperCase());
        } catch (Exception e) {
            throw new RuntimeException("Invalid role provided");
        }
    }

    // ✅ CREATE (Only ADMIN)
    @PostMapping
    public FinancialRecord createRecord(
            @RequestHeader("role") String role,
            @Valid @RequestBody FinancialRecord record) {

        Role userRole = getRole(role);

        if (userRole != Role.ADMIN) {
            throw new RuntimeException("Access Denied: Only ADMIN can create records");
        }

        return recordService.createRecord(record);
    }

    // ✅ GET ALL (ALL ROLES)
    @GetMapping
    public List<FinancialRecord> getRecords(
            @RequestHeader("role") String role) {

        getRole(role); // just validate role
        return recordService.getAllRecords();
    }

    // ✅ DELETE (Only ADMIN)
    @DeleteMapping("/{id}")
    public String deleteRecord(
            @RequestHeader("role") String role,
            @PathVariable Long id) {

        Role userRole = getRole(role);

        if (userRole != Role.ADMIN) {
            throw new RuntimeException("Access Denied: Only ADMIN can delete records");
        }

        recordService.deleteRecord(id);
        return "Deleted successfully";
    }

    // ✅ SUMMARY (ADMIN + ANALYST)
    @GetMapping("/summary")
    public Map<String, Double> getSummary(
            @RequestHeader("role") String role) {

        Role userRole = getRole(role);

        if (userRole == Role.VIEWER) {
            throw new RuntimeException("Access Denied: VIEWER cannot access summary");
        }

        Double income = recordService.getTotalIncome();
        Double expense = recordService.getTotalExpense();
        Double balance = recordService.getBalance();

        Map<String, Double> result = new HashMap<>();
        result.put("totalIncome", income);
        result.put("totalExpense", expense);
        result.put("balance", balance);

        return result;
    }

    // ✅ CATEGORY SUMMARY (ADMIN + ANALYST)
    @GetMapping("/category-summary")
    public Map<String, Double> categorySummary(
            @RequestHeader("role") String role) {

        Role userRole = getRole(role);

        if (userRole == Role.VIEWER) {
            throw new RuntimeException("Access Denied: VIEWER cannot access category summary");
        }

        return recordService.getCategorySummary();
    }
}