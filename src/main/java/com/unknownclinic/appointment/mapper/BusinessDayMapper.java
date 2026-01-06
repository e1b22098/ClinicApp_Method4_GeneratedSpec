package com.unknownclinic.appointment.mapper;

import com.unknownclinic.appointment.entity.BusinessDay;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface BusinessDayMapper {
    BusinessDay findByDate(@Param("businessDate") LocalDate businessDate);
    List<BusinessDay> findAvailableDates();
    List<BusinessDay> findAll();
    void insert(BusinessDay businessDay);
    void update(@Param("businessDate") LocalDate businessDate, @Param("isOpen") Boolean isOpen);
    void delete(@Param("businessDate") LocalDate businessDate);
    boolean exists(@Param("businessDate") LocalDate businessDate);
}

