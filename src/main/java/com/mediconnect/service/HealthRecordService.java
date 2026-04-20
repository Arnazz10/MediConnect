package com.mediconnect.service;

import com.mediconnect.entity.HealthRecord;
import com.mediconnect.entity.Patient;
import com.mediconnect.repository.HealthRecordRepository;
import com.mediconnect.repository.PatientRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HealthRecordService {

    private final HealthRecordRepository healthRecordRepository;
    private final PatientRepository patientRepository;

    public List<HealthRecord> findByPatient(Long patientId) {
        return healthRecordRepository.findByPatientId(patientId);
    }

    public HealthRecord create(Long patientId, HealthRecord healthRecord) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found"));
        healthRecord.setPatient(patient);
        return healthRecordRepository.save(healthRecord);
    }
}
