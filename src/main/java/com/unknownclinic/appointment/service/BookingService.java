package com.unknownclinic.appointment.service;

import com.unknownclinic.appointment.entity.Booking;
import com.unknownclinic.appointment.entity.BusinessDay;
import com.unknownclinic.appointment.mapper.BookingMapper;
import com.unknownclinic.appointment.mapper.BusinessDayMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingMapper bookingMapper;

    @Autowired
    private BusinessDayMapper businessDayMapper;

    public Booking findById(Long bookingId) {
        return bookingMapper.findById(bookingId);
    }

    public List<Booking> findByPatientId(Long patientId) {
        return bookingMapper.findByPatientId(patientId);
    }

    public List<Booking> findByDate(LocalDate bookingDate) {
        return bookingMapper.findByDate(bookingDate);
    }

    @Transactional
    public void createBooking(Booking booking) {
        // 業務ルールチェック1: 予約は営業日のみ可能
        BusinessDay businessDay = businessDayMapper.findByDate(booking.getBookingDate());
        if (businessDay == null || !businessDay.getIsOpen()) {
            throw new IllegalArgumentException("選択された日付は営業日ではありません。");
        }

        // 業務ルールチェック2: 同一時間枠に対する重複予約は不可
        int existingCount = bookingMapper.countByDateAndTimeSlot(
            booking.getBookingDate(), 
            booking.getTimeSlot()
        );
        if (existingCount > 0) {
            throw new IllegalArgumentException("選択された時間枠は既に予約が埋まっています。");
        }

        booking.setStatus("予約済");
        bookingMapper.insert(booking);
    }

    @Transactional
    public void cancelBooking(Long bookingId, Long patientId) {
        Booking booking = bookingMapper.findById(bookingId);
        
        if (booking == null) {
            throw new IllegalArgumentException("予約が見つかりません。");
        }

        // 患者本人の予約かチェック
        if (!booking.getPatientId().equals(patientId)) {
            throw new IllegalArgumentException("この予約をキャンセルする権限がありません。");
        }

        // 業務ルールチェック3: キャンセルは診療日前日まで可能
        LocalDate today = LocalDate.now();
        LocalDate bookingDate = booking.getBookingDate();
        
        if (bookingDate.isBefore(today.plusDays(1))) {
            throw new IllegalArgumentException("キャンセルは診療日の前日まで可能です。");
        }

        if (!"予約済".equals(booking.getStatus())) {
            throw new IllegalArgumentException("既にキャンセル済みの予約です。");
        }

        bookingMapper.updateStatus(bookingId, "キャンセル");
    }

    public boolean isTimeSlotAvailable(LocalDate bookingDate, String timeSlot) {
        BusinessDay businessDay = businessDayMapper.findByDate(bookingDate);
        if (businessDay == null || !businessDay.getIsOpen()) {
            return false;
        }
        
        int count = bookingMapper.countByDateAndTimeSlot(bookingDate, timeSlot);
        return count == 0;
    }
}

