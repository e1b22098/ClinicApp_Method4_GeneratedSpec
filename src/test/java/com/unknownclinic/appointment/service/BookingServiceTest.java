package com.unknownclinic.appointment.service;

import com.unknownclinic.appointment.entity.Booking;
import com.unknownclinic.appointment.entity.BusinessDay;
import com.unknownclinic.appointment.mapper.BookingMapper;
import com.unknownclinic.appointment.mapper.BusinessDayMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingMapper bookingMapper;

    @Mock
    private BusinessDayMapper businessDayMapper;

    @InjectMocks
    private BookingService bookingService;

    private Booking testBooking;
    private BusinessDay testBusinessDay;

    @BeforeEach
    void setUp() {
        testBooking = new Booking();
        testBooking.setPatientId(1L);
        testBooking.setBookingDate(LocalDate.now().plusDays(2));
        testBooking.setTimeSlot("10:00");
        testBooking.setStatus("予約済");

        testBusinessDay = new BusinessDay();
        testBusinessDay.setBusinessDate(LocalDate.now().plusDays(2));
        testBusinessDay.setIsOpen(true);
    }

    @Test
    void testCreateBooking_Success() {
        // Given
        when(businessDayMapper.findByDate(any(LocalDate.class))).thenReturn(testBusinessDay);
        when(bookingMapper.countByDateAndTimeSlot(any(LocalDate.class), anyString())).thenReturn(0);
        doAnswer(invocation -> {
            Booking booking = invocation.getArgument(0);
            booking.setBookingId(1L);
            return null;
        }).when(bookingMapper).insert(any(Booking.class));

        // When
        assertDoesNotThrow(() -> bookingService.createBooking(testBooking));

        // Then
        verify(businessDayMapper, times(1)).findByDate(testBooking.getBookingDate());
        verify(bookingMapper, times(1)).countByDateAndTimeSlot(testBooking.getBookingDate(), testBooking.getTimeSlot());
        verify(bookingMapper, times(1)).insert(testBooking);
        assertEquals("予約済", testBooking.getStatus());
    }

    @Test
    void testCreateBooking_Failure_NotBusinessDay() {
        // Given
        when(businessDayMapper.findByDate(any(LocalDate.class))).thenReturn(null);

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> bookingService.createBooking(testBooking));
        assertEquals("選択された日付は営業日ではありません。", exception.getMessage());
        verify(bookingMapper, never()).insert(any(Booking.class));
    }

    @Test
    void testCreateBooking_Failure_BusinessDayClosed() {
        // Given
        BusinessDay closedDay = new BusinessDay();
        closedDay.setBusinessDate(testBooking.getBookingDate());
        closedDay.setIsOpen(false);
        when(businessDayMapper.findByDate(any(LocalDate.class))).thenReturn(closedDay);

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> bookingService.createBooking(testBooking));
        assertEquals("選択された日付は営業日ではありません。", exception.getMessage());
        verify(bookingMapper, never()).insert(any(Booking.class));
    }

    @Test
    void testCreateBooking_Failure_DuplicateTimeSlot() {
        // Given
        when(businessDayMapper.findByDate(any(LocalDate.class))).thenReturn(testBusinessDay);
        when(bookingMapper.countByDateAndTimeSlot(any(LocalDate.class), anyString())).thenReturn(1);

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> bookingService.createBooking(testBooking));
        assertEquals("選択された時間枠は既に予約が埋まっています。", exception.getMessage());
        verify(bookingMapper, never()).insert(any(Booking.class));
    }

    @Test
    void testCancelBooking_Success() {
        // Given
        Long bookingId = 1L;
        Long patientId = 1L;
        Booking existingBooking = new Booking();
        existingBooking.setBookingId(bookingId);
        existingBooking.setPatientId(patientId);
        existingBooking.setBookingDate(LocalDate.now().plusDays(2));
        existingBooking.setStatus("予約済");

        when(bookingMapper.findById(bookingId)).thenReturn(existingBooking);
        doNothing().when(bookingMapper).updateStatus(bookingId, "キャンセル");

        // When
        assertDoesNotThrow(() -> bookingService.cancelBooking(bookingId, patientId));

        // Then
        verify(bookingMapper, times(1)).findById(bookingId);
        verify(bookingMapper, times(1)).updateStatus(bookingId, "キャンセル");
    }

    @Test
    void testCancelBooking_Failure_BookingNotFound() {
        // Given
        Long bookingId = 999L;
        Long patientId = 1L;
        when(bookingMapper.findById(bookingId)).thenReturn(null);

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> bookingService.cancelBooking(bookingId, patientId));
        assertEquals("予約が見つかりません。", exception.getMessage());
        verify(bookingMapper, never()).updateStatus(anyLong(), anyString());
    }

    @Test
    void testCancelBooking_Failure_WrongPatient() {
        // Given
        Long bookingId = 1L;
        Long patientId = 1L;
        Long otherPatientId = 2L;
        Booking existingBooking = new Booking();
        existingBooking.setBookingId(bookingId);
        existingBooking.setPatientId(otherPatientId);
        existingBooking.setBookingDate(LocalDate.now().plusDays(2));
        existingBooking.setStatus("予約済");

        when(bookingMapper.findById(bookingId)).thenReturn(existingBooking);

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> bookingService.cancelBooking(bookingId, patientId));
        assertEquals("この予約をキャンセルする権限がありません。", exception.getMessage());
        verify(bookingMapper, never()).updateStatus(anyLong(), anyString());
    }

    @Test
    void testCancelBooking_Failure_TooLate() {
        // Given
        Long bookingId = 1L;
        Long patientId = 1L;
        Booking existingBooking = new Booking();
        existingBooking.setBookingId(bookingId);
        existingBooking.setPatientId(patientId);
        existingBooking.setBookingDate(LocalDate.now()); // 今日の予約
        existingBooking.setStatus("予約済");

        when(bookingMapper.findById(bookingId)).thenReturn(existingBooking);

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> bookingService.cancelBooking(bookingId, patientId));
        assertEquals("キャンセルは診療日の前日まで可能です。", exception.getMessage());
        verify(bookingMapper, never()).updateStatus(anyLong(), anyString());
    }

    @Test
    void testCancelBooking_Failure_AlreadyCancelled() {
        // Given
        Long bookingId = 1L;
        Long patientId = 1L;
        Booking existingBooking = new Booking();
        existingBooking.setBookingId(bookingId);
        existingBooking.setPatientId(patientId);
        existingBooking.setBookingDate(LocalDate.now().plusDays(2));
        existingBooking.setStatus("キャンセル");

        when(bookingMapper.findById(bookingId)).thenReturn(existingBooking);

        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
            () -> bookingService.cancelBooking(bookingId, patientId));
        assertEquals("既にキャンセル済みの予約です。", exception.getMessage());
        verify(bookingMapper, never()).updateStatus(anyLong(), anyString());
    }

    @Test
    void testFindByPatientId() {
        // Given
        Long patientId = 1L;
        List<Booking> bookings = new ArrayList<>();
        bookings.add(testBooking);
        when(bookingMapper.findByPatientId(patientId)).thenReturn(bookings);

        // When
        List<Booking> result = bookingService.findByPatientId(patientId);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(bookingMapper, times(1)).findByPatientId(patientId);
    }

    @Test
    void testIsTimeSlotAvailable_Available() {
        // Given
        LocalDate date = LocalDate.now().plusDays(2);
        String timeSlot = "10:00";
        when(businessDayMapper.findByDate(date)).thenReturn(testBusinessDay);
        when(bookingMapper.countByDateAndTimeSlot(date, timeSlot)).thenReturn(0);

        // When
        boolean result = bookingService.isTimeSlotAvailable(date, timeSlot);

        // Then
        assertTrue(result);
    }

    @Test
    void testIsTimeSlotAvailable_NotAvailable_NotBusinessDay() {
        // Given
        LocalDate date = LocalDate.now().plusDays(2);
        String timeSlot = "10:00";
        when(businessDayMapper.findByDate(date)).thenReturn(null);

        // When
        boolean result = bookingService.isTimeSlotAvailable(date, timeSlot);

        // Then
        assertFalse(result);
    }

    @Test
    void testIsTimeSlotAvailable_NotAvailable_AlreadyBooked() {
        // Given
        LocalDate date = LocalDate.now().plusDays(2);
        String timeSlot = "10:00";
        when(businessDayMapper.findByDate(date)).thenReturn(testBusinessDay);
        when(bookingMapper.countByDateAndTimeSlot(date, timeSlot)).thenReturn(1);

        // When
        boolean result = bookingService.isTimeSlotAvailable(date, timeSlot);

        // Then
        assertFalse(result);
    }
}

