package com.mediconnect.service;

import com.mediconnect.entity.Patient;
import com.mediconnect.repository.PatientRepository;
import com.mediconnect.specification.PatientSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public Page<Patient> findPatients(String name, String gender, Integer minAge, Integer maxAge, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "name"));
        Specification<Patient> spec = Specification.where(PatientSpecification.hasName(name))
                .and(PatientSpecification.hasGender(gender))
                .and(PatientSpecification.ageGreaterThanOrEqualTo(minAge))
                .and(PatientSpecification.ageLessThanOrEqualTo(maxAge));
        return patientRepository.findAll(spec, pageable);
    }

    public Patient findById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found"));
    }

    public Patient create(Patient patient) {
        return patientRepository.save(patient);
    }

    public Patient update(Long id, Patient patient) {
        Patient existing = findById(id);
        existing.setName(patient.getName());
        existing.setAge(patient.getAge());
        existing.setGender(patient.getGender());
        existing.setEmail(patient.getEmail());
        return patientRepository.save(existing);
    }

    public void delete(Long id) {
        patientRepository.deleteById(id);
    }
}
