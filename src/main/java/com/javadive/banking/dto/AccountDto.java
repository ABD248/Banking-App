package com.javadive.banking.dto;

public record AccountDto(
        Long id,
        String accountHolderName,
        double accountBalance) {
}