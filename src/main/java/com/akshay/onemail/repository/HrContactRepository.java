package com.akshay.onemail.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akshay.onemail.entity.HrContact;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HrContactRepository
        extends JpaRepository<HrContact, Long> {

    boolean existsByEmailIdIgnoreCase(String emailId);

    boolean existsByEmailIdIgnoreCaseAndIdNot(
        String emailId, Long id
    );

    List<HrContact> findByHrNameContainingIgnoreCase(
        String hrName
    );

    List<HrContact> findByCompanyNameContainingIgnoreCase(
        String companyName
    );

    List<HrContact> findByJobRoleContainingIgnoreCase(
        String jobRole
    );

    List<HrContact> findByLocationContainingIgnoreCase(
        String location
    );

    List<HrContact> findByJobRoleContainingIgnoreCaseAndLocationContainingIgnoreCase(
        String jobRole, String location
    );
}
