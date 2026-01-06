package com.unknownclinic.appointment.controller;

import com.unknownclinic.appointment.entity.Booking;
import com.unknownclinic.appointment.entity.BusinessDay;
import com.unknownclinic.appointment.service.BookingService;
import com.unknownclinic.appointment.service.BusinessDayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private BusinessDayService businessDayService;

    @GetMapping("/login")
    public String loginPage() {
        return "admin/login";
    }

    @GetMapping("/bookings")
    public String bookingsPage(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date, 
                               Model model) {
        if (date == null) {
            date = LocalDate.now();
        }
        
        List<Booking> bookings = bookingService.findByDate(date);
        model.addAttribute("bookings", bookings);
        model.addAttribute("selectedDate", date);
        return "admin/bookings";
    }

    @GetMapping("/business-days")
    public String businessDaysPage(Model model) {
        List<BusinessDay> businessDays = businessDayService.findAll();
        model.addAttribute("businessDays", businessDays);
        model.addAttribute("businessDay", new BusinessDay());
        return "admin/business-days";
    }

    @PostMapping("/business-days/add")
    public String addBusinessDay(@ModelAttribute BusinessDay businessDay, RedirectAttributes redirectAttributes) {
        try {
            businessDayService.registerBusinessDay(businessDay);
            redirectAttributes.addFlashAttribute("successMessage", "営業日を登録しました。");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "営業日の登録に失敗しました。");
        }
        return "redirect:/admin/business-days";
    }

    @PostMapping("/business-days/update")
    public String updateBusinessDay(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate businessDate,
                                    @RequestParam Boolean isOpen,
                                    RedirectAttributes redirectAttributes) {
        try {
            businessDayService.updateBusinessDay(businessDate, isOpen);
            redirectAttributes.addFlashAttribute("successMessage", "営業日を更新しました。");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "営業日の更新に失敗しました。");
        }
        return "redirect:/admin/business-days";
    }

    @PostMapping("/business-days/delete")
    public String deleteBusinessDay(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate businessDate,
                                    RedirectAttributes redirectAttributes) {
        try {
            businessDayService.deleteBusinessDay(businessDate);
            redirectAttributes.addFlashAttribute("successMessage", "営業日を削除しました。");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "営業日の削除に失敗しました。");
        }
        return "redirect:/admin/business-days";
    }

    @GetMapping("/home")
    public String home() {
        return "admin/home";
    }
}

