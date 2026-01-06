package com.unknownclinic.appointment.controller;

import com.unknownclinic.appointment.entity.Booking;
import com.unknownclinic.appointment.entity.BusinessDay;
import com.unknownclinic.appointment.entity.Patient;
import com.unknownclinic.appointment.service.BookingService;
import com.unknownclinic.appointment.service.BusinessDayService;
import com.unknownclinic.appointment.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private BusinessDayService businessDayService;

    @GetMapping("/login")
    public String loginPage() {
        return "patient/login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("patient", new Patient());
        return "patient/register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute Patient patient, RedirectAttributes redirectAttributes) {
        try {
            patientService.register(patient);
            redirectAttributes.addFlashAttribute("successMessage", "登録が完了しました。ログインしてください。");
            return "redirect:/patient/login";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/patient/register";
        }
    }

    @GetMapping("/password-reset")
    public String passwordResetPage() {
        return "patient/password-reset";
    }

    @PostMapping("/password-reset")
    public String passwordReset(@RequestParam String cardNumber, 
                                @RequestParam String newPassword,
                                RedirectAttributes redirectAttributes) {
        try {
            Patient patient = patientService.findByCardNumber(cardNumber);
            if (patient == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "診察券番号が見つかりません。");
                return "redirect:/patient/password-reset";
            }
            patientService.updatePassword(patient.getPatientId(), newPassword);
            redirectAttributes.addFlashAttribute("successMessage", "パスワードを更新しました。");
            return "redirect:/patient/login";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "パスワードの更新に失敗しました。");
            return "redirect:/patient/password-reset";
        }
    }

    @GetMapping("/booking/create")
    public String bookingCreatePage(Model model) {
        List<BusinessDay> availableDates = businessDayService.findAvailableDates();
        model.addAttribute("availableDates", availableDates);
        model.addAttribute("booking", new Booking());
        
        // 時間枠のリスト
        String[] timeSlots = {"09:00", "09:30", "10:00", "10:30", "11:00", "11:30", 
                              "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", 
                              "16:00", "16:30", "17:00"};
        model.addAttribute("timeSlots", timeSlots);
        
        return "patient/booking-create";
    }

    @PostMapping("/booking/create")
    public String createBooking(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate bookingDate,
            @RequestParam String timeSlot,
            RedirectAttributes redirectAttributes) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            Long patientId = ((Patient) auth.getPrincipal()).getPatientId();
            
            Booking booking = new Booking();
            booking.setPatientId(patientId);
            booking.setBookingDate(bookingDate);
            booking.setTimeSlot(timeSlot);
            
            bookingService.createBooking(booking);
            redirectAttributes.addFlashAttribute("successMessage", "予約を作成しました。");
            return "redirect:/patient/booking/confirm?bookingId=" + booking.getBookingId();
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/patient/booking/create";
        }
    }

    @GetMapping("/booking/confirm")
    public String bookingConfirmPage(@RequestParam Long bookingId, Model model) {
        Booking booking = bookingService.findById(bookingId);
        if (booking == null) {
            return "redirect:/patient/booking/list";
        }
        model.addAttribute("booking", booking);
        return "patient/booking-confirm";
    }

    @GetMapping("/booking/list")
    public String bookingListPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Long patientId = ((Patient) auth.getPrincipal()).getPatientId();
        
        List<Booking> bookings = bookingService.findByPatientId(patientId);
        model.addAttribute("bookings", bookings);
        return "patient/booking-list";
    }

    @PostMapping("/booking/cancel")
    public String cancelBooking(@RequestParam Long bookingId, RedirectAttributes redirectAttributes) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            Long patientId = ((Patient) auth.getPrincipal()).getPatientId();
            
            bookingService.cancelBooking(bookingId, patientId);
            redirectAttributes.addFlashAttribute("successMessage", "予約をキャンセルしました。");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/patient/booking/list";
    }

    @GetMapping("/home")
    public String home() {
        return "patient/home";
    }
}

