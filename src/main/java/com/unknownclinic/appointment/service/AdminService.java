package com.unknownclinic.appointment.service;

import com.unknownclinic.appointment.entity.Admin;
import com.unknownclinic.appointment.mapper.AdminMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminMapper adminMapper;

    public Admin findByAdminId(String adminId) {
        return adminMapper.findByAdminId(adminId);
    }
}

