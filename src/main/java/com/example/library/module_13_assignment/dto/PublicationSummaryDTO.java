package com.example.library.module_13_assignment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PublicationSummaryDTO {
    private long totalBooks;
    private int totalAvailableCopies;
}
