package com.unknownclinic.appointment.mapper;

import com.unknownclinic.appointment.entity.Booking;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface BookingMapper {
    Booking findById(@Param("bookingId") Long bookingId);
    List<Booking> findByPatientId(@Param("patientId") Long patientId);
    List<Booking> findByDate(@Param("bookingDate") LocalDate bookingDate);
    Booking findByDateAndTimeSlot(@Param("bookingDate") LocalDate bookingDate, @Param("timeSlot") String timeSlot);
    void insert(Booking booking);
    void updateStatus(@Param("bookingId") Long bookingId, @Param("status") String status);
    int countByDateAndTimeSlot(@Param("bookingDate") LocalDate bookingDate, @Param("timeSlot") String timeSlot);
}

