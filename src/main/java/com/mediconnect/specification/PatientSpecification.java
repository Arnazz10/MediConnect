package com.mediconnect.specification;

import com.mediconnect.entity.Patient;
import org.springframework.data.jpa.domain.Specification;

public final class PatientSpecification {

    private PatientSpecification() {
    }

    public static Specification<Patient> hasName(String name) {
        return (root, query, cb) -> name == null || name.isBlank()
                ? cb.conjunction()
                : cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<Patient> hasGender(String gender) {
        return (root, query, cb) -> gender == null || gender.isBlank()
                ? cb.conjunction()
                : cb.equal(cb.lower(root.get("gender")), gender.toLowerCase());
    }

    public static Specification<Patient> ageGreaterThanOrEqualTo(Integer minAge) {
        return (root, query, cb) -> minAge == null ? cb.conjunction() : cb.greaterThanOrEqualTo(root.get("age"), minAge);
    }

    public static Specification<Patient> ageLessThanOrEqualTo(Integer maxAge) {
        return (root, query, cb) -> maxAge == null ? cb.conjunction() : cb.lessThanOrEqualTo(root.get("age"), maxAge);
    }
}
