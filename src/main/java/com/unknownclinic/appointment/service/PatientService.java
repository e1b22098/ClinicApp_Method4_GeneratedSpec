package com.unknownclinic.appointment.service;

import com.unknownclinic.appointment.entity.Patient;
import com.unknownclinic.appointment.mapper.PatientMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PatientService {

    @Autowired
    private PatientMapper patientMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Patient findByCardNumber(String cardNumber) {
        return patientMapper.findByCardNumber(cardNumber);
    }

    public Patient findById(Long patientId) {
        return patientMapper.findById(patientId);
    }

    @Transactional
    public void register(Patient patient) {
        // 診察券番号の重複チェック
        if (patientMapper.existsByCardNumber(patient.getCardNumber())) {
            throw new IllegalArgumentException("この診察券番号は既に登録されています。");
        }

        // パスワードをハッシュ化
        String hashedPassword = passwordEncoder.encode(patient.getPassword());
        patient.setPassword(hashedPassword);

        patientMapper.insert(patient);
    }

    @Transactional
    public void updatePassword(Long patientId, String newPassword) {
        String hashedPassword = passwordEncoder.encode(newPassword);
        patientMapper.updatePassword(patientId, hashedPassword);
    }

    public boolean existsByCardNumber(String cardNumber) {
        return patientMapper.existsByCardNumber(cardNumber);
    }
}

