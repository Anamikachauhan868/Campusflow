package com.campusflow;
public interface EnrollmentRepository extends org.springframework.data.jpa.repository.JpaRepository<Enrollment, Long> {
    void deleteByStudentId(Long studentId);
}
