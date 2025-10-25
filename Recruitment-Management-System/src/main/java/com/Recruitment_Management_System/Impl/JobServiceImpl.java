package com.Recruitment_Management_System.Impl;

import com.Recruitment_Management_System.Entity.Job;
import com.Recruitment_Management_System.Entity.User;
import com.Recruitment_Management_System.Service.JobService;
import com.Recruitment_Management_System.reposatory.JobRepository;
import com.Recruitment_Management_System.reposatory.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    @Override
    public Job createJob(Job job, Long adminId) {
        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        job.setPostedBy(admin);
        job.setPostedOn(LocalDateTime.now());
        job.setTotalApplications(0);

        return jobRepository.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public Job getJobById(Long jobId) {
        return jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
    }
}

