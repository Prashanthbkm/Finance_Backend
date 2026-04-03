
package com.finance.finance_backend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class RecordDTO {
    private double amount;
    private String type;
    private String category;
    private LocalDate date;
    private String notes;
}