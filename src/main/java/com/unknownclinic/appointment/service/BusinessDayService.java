package com.unknownclinic.appointment.service;

import com.unknownclinic.appointment.entity.BusinessDay;
import com.unknownclinic.appointment.mapper.BusinessDayMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BusinessDayService {

    @Autowired
    private BusinessDayMapper businessDayMapper;

    public BusinessDay findByDate(LocalDate businessDate) {
        return businessDayMapper.findByDate(businessDate);
    }

    public List<BusinessDay> findAvailableDates() {
        return businessDayMapper.findAvailableDates();
    }

    public List<BusinessDay> findAll() {
        return businessDayMapper.findAll();
    }

    @Transactional
    public void registerBusinessDay(BusinessDay businessDay) {
        if (businessDayMapper.exists(businessDay.getBusinessDate())) {
            businessDayMapper.update(businessDay.getBusinessDate(), businessDay.getIsOpen());
        } else {
            businessDayMapper.insert(businessDay);
        }
    }

    @Transactional
    public void deleteBusinessDay(LocalDate businessDate) {
        businessDayMapper.delete(businessDate);
    }

    @Transactional
    public void updateBusinessDay(LocalDate businessDate, Boolean isOpen) {
        if (businessDayMapper.exists(businessDate)) {
            businessDayMapper.update(businessDate, isOpen);
        } else {
            BusinessDay businessDay = new BusinessDay();
            businessDay.setBusinessDate(businessDate);
            businessDay.setIsOpen(isOpen);
            businessDayMapper.insert(businessDay);
        }
    }
}

