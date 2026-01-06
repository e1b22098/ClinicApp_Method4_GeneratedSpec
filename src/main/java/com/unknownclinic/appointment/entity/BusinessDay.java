package com.unknownclinic.appointment.entity;

import java.time.LocalDate;

/**
 * 営業日エンティティ
 */
public class BusinessDay {
    private LocalDate businessDate;
    private Boolean isOpen;

    // Getters and Setters
    public LocalDate getBusinessDate() {
        return businessDate;
    }

    public void setBusinessDate(LocalDate businessDate) {
        this.businessDate = businessDate;
    }

    public Boolean getIsOpen() {
        return isOpen;
    }

    public void setIsOpen(Boolean isOpen) {
        this.isOpen = isOpen;
    }
}

