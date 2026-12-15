package com.jobtrack.entity;
import jakarta.persistence.*; import com.fasterxml.jackson.annotation.JsonIgnore; import java.time.LocalDate;
@Entity @Table(name="job_applications") public class JobApplication {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String company;
 @Column(nullable=false) private String role;
 private String location; private String jobType; private String jobUrl;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Status status=Status.APPLIED;
 private LocalDate appliedDate=LocalDate.now(); private LocalDate interviewDate; @Column(length=2000) private String notes;
 @JsonIgnore @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id") private User user;
 public enum Status { APPLIED, SHORTLISTED, INTERVIEW, SELECTED, REJECTED }
 public Long getId(){return id;} public String getCompany(){return company;} public void setCompany(String v){company=v;} public String getRole(){return role;} public void setRole(String v){role=v;} public String getLocation(){return location;} public void setLocation(String v){location=v;} public String getJobType(){return jobType;} public void setJobType(String v){jobType=v;} public String getJobUrl(){return jobUrl;} public void setJobUrl(String v){jobUrl=v;} public Status getStatus(){return status;} public void setStatus(Status v){status=v;} public LocalDate getAppliedDate(){return appliedDate;} public void setAppliedDate(LocalDate v){appliedDate=v;} public LocalDate getInterviewDate(){return interviewDate;} public void setInterviewDate(LocalDate v){interviewDate=v;} public String getNotes(){return notes;} public void setNotes(String v){notes=v;} public User getUser(){return user;} public void setUser(User v){user=v;}
}
