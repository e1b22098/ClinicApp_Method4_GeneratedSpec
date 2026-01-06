package com.unknownclinic.appointment.mapper;

import com.unknownclinic.appointment.entity.Patient;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface PatientMapper {
    Patient findByCardNumber(@Param("cardNumber") String cardNumber);
    Patient findById(@Param("patientId") Long patientId);
    void insert(Patient patient);
    void updatePassword(@Param("patientId") Long patientId, @Param("password") String password);
    boolean existsByCardNumber(@Param("cardNumber") String cardNumber);
}

