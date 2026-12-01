package com.akshay.onemail.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akshay.onemail.entity.HrContact;

import java.util.List;

public interface HrContactRepository
        extends JpaRepository<HrContact, Long> {

    boolean existsByEmailIdIgnoreCase(String emailId);

    List<HrContact> findByCompanyNameContainingIgnoreCase(
            String companyName
    );

    List<HrContact> findByJobRoleContainingIgnoreCase(
            String jobRole
    );

    List<HrContact> findByLocationContainingIgnoreCase(
            String location
    );
}
