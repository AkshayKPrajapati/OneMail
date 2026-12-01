package com.akshay.onemail.controller;





import com.akshay.onemail.dto.HrContactRequest;
import com.akshay.onemail.dto.HrContactResponse;
import com.akshay.onemail.service.HrContactService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class HrContactController {

    private final HrContactService service;

    public HrContactController(HrContactService service) {
        this.service = service;
    }

    // Create HR contact
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HrContactResponse create(
        @Valid @RequestBody HrContactRequest request
    ) {
        return service.create(request);
    }

    // Get all contacts
    @GetMapping
    public List<HrContactResponse> getAll() {
        return service.getAll();
    }

    // Get contact by ID
    @GetMapping("/{id}")
    public HrContactResponse getById(
        @PathVariable Long id
    ) {
        return service.getById(id);
    }

    // Update contact
    @PutMapping("/{id}")
    public HrContactResponse update(
        @PathVariable Long id,
        @Valid @RequestBody HrContactRequest request
    ) {
        return service.update(id, request);
    }

    // Delete contact
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // Search contacts
    @GetMapping("/search")
    public List<HrContactResponse> search(
        @RequestParam(required = false) String hrName,
        @RequestParam(required = false) String companyName,
        @RequestParam(required = false) String jobRole,
        @RequestParam(required = false) String location
    ) {
        return service.search(
            hrName, companyName, jobRole, location
        );
    }
}
