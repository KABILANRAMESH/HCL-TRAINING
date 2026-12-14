
package com.hospital.opd.doctor;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    boolean existsByEmail(String email);

    boolean existsByAppUserId(Long appUserId);

    Optional<Doctor> findByAppUserEmail(String email);
}
