package com.jobtrack.repository;
import com.jobtrack.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface JobApplicationRepository extends JpaRepository<JobApplication,Long>{List<JobApplication> findByUserIdOrderByAppliedDateDesc(Long userId); Optional<JobApplication> findByIdAndUserId(Long id,Long userId);}
