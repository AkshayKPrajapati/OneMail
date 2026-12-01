package com.akshay.onemail.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "hr_contacts", indexes = { @Index(name = "idx_hr_email", columnList = "email_id"),
		@Index(name = "idx_hr_company", columnList = "company_name"),
		@Index(name = "idx_hr_location", columnList = "location"),
		@Index(name = "idx_hr_job_role", columnList = "job_role") })
public class HrContact {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "hr_name", nullable = false, length = 150)
	private String hrName;

	@Column(name = "email_id", nullable = false, length = 254)
	private String emailId;

	@Column(name = "company_name", nullable = false, length = 200)
	private String companyName;

	@Column(name = "job_role", nullable = false, length = 150)
	private String jobRole;

	@Column(name = "location", nullable = false, length = 150)
	private String location;

	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;

	@PrePersist
	public void onCreate() {
		createdAt = LocalDateTime.now();
	}

	public HrContact() {
	}

	public Long getId() {
		return id;
	}

	public String getHrName() {
		return hrName;
	}

	public void setHrName(String hrName) {
		this.hrName = hrName;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getJobRole() {
		return jobRole;
	}

	public void setJobRole(String jobRole) {
		this.jobRole = jobRole;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
}
