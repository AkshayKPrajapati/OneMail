package com.akshay.onemail.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.akshay.onemail.dto.HrContactRequest;
import com.akshay.onemail.dto.HrContactResponse;
import com.akshay.onemail.entity.HrContact;
import com.akshay.onemail.exception.DuplicateEmailException;
import com.akshay.onemail.exception.ResourceNotFoundException;
import com.akshay.onemail.repository.HrContactRepository;

import java.util.List;

@Service
@Transactional
public class HrContactService {

    private final HrContactRepository repository;

    public HrContactService(HrContactRepository repository) {
        this.repository = repository;
    }

    public HrContactResponse create(HrContactRequest request) {

        String email = request.emailId().trim();

        if (repository.existsByEmailIdIgnoreCase(email)) {
            throw new DuplicateEmailException(
                "Email already exists: " + email
            );
        }

        HrContact contact = new HrContact();

        copyRequest(contact, request);

        return toResponse(repository.save(contact));
    }

    @Transactional(readOnly = true)
    public List<HrContactResponse> getAll() {

        return repository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public HrContactResponse getById(Long id) {

        return toResponse(findContact(id));
    }

    public HrContactResponse update(
        Long id,
        HrContactRequest request
    ) {

        HrContact contact = findContact(id);

        String email = request.emailId().trim();

        if (repository.existsByEmailIdIgnoreCaseAndIdNot(
                email, id)) {

            throw new DuplicateEmailException(
                "Email already belongs to another contact"
            );
        }

        copyRequest(contact, request);

        return toResponse(repository.save(contact));
    }

    public void delete(Long id) {

        HrContact contact = findContact(id);

        repository.delete(contact);
    }

    @Transactional(readOnly = true)
    public List<HrContactResponse> search(
        String hrName,
        String companyName,
        String jobRole,
        String location
    ) {

        return repository.findAll()
            .stream()
            .filter(c -> matches(c.getHrName(), hrName))
            .filter(c -> matches(c.getCompanyName(), companyName))
            .filter(c -> matches(c.getJobRole(), jobRole))
            .filter(c -> matches(c.getLocation(), location))
            .map(this::toResponse)
            .toList();
    }

    private boolean matches(String actual, String filter) {

        return filter == null || filter.isBlank()
            || actual.toLowerCase().contains(
                filter.trim().toLowerCase()
            );
    }

    private HrContact findContact(Long id) {

        return repository.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException(
                    "HR contact not found with ID: " + id
                )
            );
    }

    private void copyRequest(
        HrContact contact,
        HrContactRequest request
    ) {

        contact.setHrName(request.hrName().trim());
        contact.setEmailId(request.emailId().trim());
        contact.setCompanyName(request.companyName().trim());
        contact.setJobRole(request.jobRole().trim());
        contact.setLocation(request.location().trim());
    }

    private HrContactResponse toResponse(HrContact c) {

        return new HrContactResponse(
            c.getId(),
            c.getHrName(),
            c.getEmailId(),
            c.getCompanyName(),
            c.getJobRole(),
            c.getLocation(),
            c.getCreatedAt()
        );
    }
}
