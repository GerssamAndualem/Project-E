package com.example.cn5224.domain.model;

import com.example.cn5224.domain.valueobject.ApplicantInfo;

public class TradeApplication {
    private Long id;
    private String licenseType;
    private ApplicantInfo applicantInfo;
    private ApplicationStatus status;
    private String reviewerName = "Not Available";
    private String approverName = "Not Available";

    public TradeApplication(Long id, String licenseType, ApplicantInfo applicantInfo, boolean priority) {
        this.id = id;
        this.licenseType = licenseType;
        this.applicantInfo = applicantInfo;
        this.status = ApplicationStatus.PENDING;
    }

    // These two methods are the key to fixing the empty H2 columns
    public String getApplicantName() {
        return (applicantInfo != null) ? applicantInfo.getName() : "Unknown";
    }

    public String getApplicantEmail() {
        return (applicantInfo != null) ? applicantInfo.getEmail() : "Unknown";
    }

    public void review(String name) {
        this.reviewerName = (name != null) ? name : "Sarah";
    }

    public void finalize(String statusStr, String name) {
        try {
            this.status = ApplicationStatus.valueOf(statusStr);
        } catch (Exception e) {
            this.status = ApplicationStatus.PENDING;
        }
        this.approverName = (name != null) ? name : "Mike";
    }

    public Long getId() { return id; }
    public String getLicenseType() { return licenseType; }
    public ApplicationStatus getStatus() { return status; }
    public String getReviewerName() { return reviewerName; }
    public String getApproverName() { return approverName; }
}