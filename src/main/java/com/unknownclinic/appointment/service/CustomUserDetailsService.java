package com.unknownclinic.appointment.service;

import com.unknownclinic.appointment.entity.Admin;
import com.unknownclinic.appointment.entity.Patient;
import com.unknownclinic.appointment.mapper.AdminMapper;
import com.unknownclinic.appointment.mapper.PatientMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private PatientMapper patientMapper;

    @Autowired
    private AdminMapper adminMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 患者として検索
        Patient patient = patientMapper.findByCardNumber(username);
        if (patient != null) {
            return new PatientUserDetails(patient);
        }

        // 管理者として検索
        Admin admin = adminMapper.findByAdminId(username);
        if (admin != null) {
            return new AdminUserDetails(admin);
        }

        throw new UsernameNotFoundException("ユーザーが見つかりません: " + username);
    }

    public static class PatientUserDetails extends Patient implements UserDetails {
        public PatientUserDetails(Patient patient) {
            setPatientId(patient.getPatientId());
            setCardNumber(patient.getCardNumber());
            setName(patient.getName());
            setBirthDate(patient.getBirthDate());
            setPhone(patient.getPhone());
            setPassword(patient.getPassword());
            setCreatedAt(patient.getCreatedAt());
        }

        @Override
        public Collection<? extends GrantedAuthority> getAuthorities() {
            Collection<GrantedAuthority> authorities = new ArrayList<>();
            authorities.add(new SimpleGrantedAuthority("ROLE_PATIENT"));
            return authorities;
        }

        @Override
        public String getUsername() {
            return getCardNumber();
        }

        @Override
        public boolean isAccountNonExpired() {
            return true;
        }

        @Override
        public boolean isAccountNonLocked() {
            return true;
        }

        @Override
        public boolean isCredentialsNonExpired() {
            return true;
        }

        @Override
        public boolean isEnabled() {
            return true;
        }
    }

    public static class AdminUserDetails extends Admin implements UserDetails {
        public AdminUserDetails(Admin admin) {
            setAdminId(admin.getAdminId());
            setAdminIdString(admin.getAdminIdString());
            setPassword(admin.getPassword());
        }

        @Override
        public Collection<? extends GrantedAuthority> getAuthorities() {
            Collection<GrantedAuthority> authorities = new ArrayList<>();
            authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
            return authorities;
        }

        @Override
        public String getUsername() {
            return getAdminIdString();
        }

        @Override
        public boolean isAccountNonExpired() {
            return true;
        }

        @Override
        public boolean isAccountNonLocked() {
            return true;
        }

        @Override
        public boolean isCredentialsNonExpired() {
            return true;
        }

        @Override
        public boolean isEnabled() {
            return true;
        }
    }
}

