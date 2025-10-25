package com.Recruitment_Management_System.Service;

import com.Recruitment_Management_System.Entity.Job;
import org.springframework.stereotype.Service;

import java.util.List;


public interface JobService {
    Job createJob(Job job, Long adminId);
    List<Job> getAllJobs();
    Job getJobById(Long jobId);
}
